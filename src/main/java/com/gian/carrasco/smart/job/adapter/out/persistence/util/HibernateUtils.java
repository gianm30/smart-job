package com.gian.carrasco.smart.job.adapter.out.persistence.util;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.hibernate.Hibernate;
import org.hibernate.collection.spi.PersistentBag;
import org.hibernate.proxy.HibernateProxy;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Log4j2
public class HibernateUtils {
    public static <T> T removeProxy(T entity) {
        var processed = Collections.newSetFromMap(new IdentityHashMap<>());
        @SuppressWarnings("unchecked")
        var realEntity = (T) Hibernate.unproxy(entity);
        removeProxy(realEntity, processed);
        return realEntity;
    }

    private static void removeProxy(Object entity, Set<Object> processed) {
        if(entity == null || processed.contains(entity))
            return;

        processed.add(entity);

        Field[] fields = entity.getClass().getDeclaredFields();
        for(Field field : fields) {
            if(Modifier.isStatic(field.getModifiers())
                    || Modifier.isFinal(field.getModifiers())
                    || field.getType() == String.class)
                continue;
            removeProxyByField(entity, field, processed);
        }
    }

    private static void removeProxyByField(Object entity, Field field,
                                           Set<Object> processed) {
        try {
            field.setAccessible(true);
            Object value = field.get(entity);
            switch(value) {
                case HibernateProxy proxy -> {
                    if(Hibernate.isInitialized(value)) {
                        var initializer = proxy.getHibernateLazyInitializer();
                        var real = initializer.getImplementation();
                        removeProxy(real, processed);
                        field.set(entity, real);
                    } else
                        field.set(entity, null);
                }
                case PersistentBag<?> bag -> {
                    if(Hibernate.isInitialized(bag)) {
                        field.set(entity, new ArrayList<>(bag));
                    } else {
                        field.set(entity, new ArrayList<>(0));
                    }
                }
                case Collection<?> collection -> {
                    for(Object item : collection)
                        removeProxy(item, processed);
                }
                case null, default -> removeProxy(value, processed);
            }
        } catch(IllegalAccessException e) {
            log.error("Error processing field {}: {}", field.getName(),
                    e.getMessage(), e);
        }
    }
}

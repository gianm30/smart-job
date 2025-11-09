package com.gian.carrasco.smart.job.adapter.out.persistence.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.NullValueCheckStrategy;

public interface EntityMapper<Model, Entity> {
    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Model toModel(Entity entity);

    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Entity toEntity(Model model);
}

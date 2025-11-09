package com.gian.carrasco.smart.job.adapter.in.web.mapper;

import com.gian.carrasco.smart.job.adapter.in.web.dto.user.creation.PhoneVo;
import com.gian.carrasco.smart.job.adapter.in.web.dto.user.creation.UserCreationRq;
import com.gian.carrasco.smart.job.adapter.in.web.dto.user.get.GetUserRs;
import com.gian.carrasco.smart.job.adapter.out.persistence.constant.RepositoryConstants;
import com.gian.carrasco.smart.job.domain.model.Phone;
import com.gian.carrasco.smart.job.domain.model.User;
import java.time.LocalDateTime;
import java.util.UUID;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = RepositoryConstants.MAPPER_PROVIDER)
public interface UserCreationWebMapper {
 @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
 @Mapping(target = "id", ignore = true)
 @Mapping(target = "active", expression = "java(true)")
 @Mapping(target = "createdAt", expression = "java(Utils.now())")
 @Mapping(target = "updatedAt", ignore = true)
 @Mapping(target = "lastLogin", expression = "java(Utils.now())")
 User toModel(UserCreationRq request);

 @Mapping(target = "id", ignore = true)
 @Mapping(target = "user", ignore = true)
 Phone toModel(PhoneVo request);
}

final class Utils {
 static LocalDateTime now() {
  return LocalDateTime.now();
 }
}

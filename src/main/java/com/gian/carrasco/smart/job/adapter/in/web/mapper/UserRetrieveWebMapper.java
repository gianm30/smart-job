package com.gian.carrasco.smart.job.adapter.in.web.mapper;

import com.gian.carrasco.smart.job.adapter.in.web.dto.user.get.GetUserRs;
import com.gian.carrasco.smart.job.adapter.out.persistence.constant.RepositoryConstants;
import com.gian.carrasco.smart.job.domain.model.User;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValueCheckStrategy;

@Mapper(componentModel = RepositoryConstants.MAPPER_PROVIDER)
public interface UserRetrieveWebMapper {
 @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
 @Mapping(target = "created", source = "createdAt")
 @Mapping(target = "modified", source = "updatedAt")
 GetUserRs toResponse(User model);

 default LocalDate toLocalDate(LocalDateTime time) {
  return time.toLocalDate();
 }
}
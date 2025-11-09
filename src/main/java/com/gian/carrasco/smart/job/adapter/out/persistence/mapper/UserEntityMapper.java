package com.gian.carrasco.smart.job.adapter.out.persistence.mapper;

import com.gian.carrasco.smart.job.adapter.out.persistence.constant.RepositoryConstants;
import com.gian.carrasco.smart.job.adapter.out.persistence.entity.UserEntity;
import com.gian.carrasco.smart.job.domain.model.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = RepositoryConstants.MAPPER_PROVIDER)
public interface UserEntityMapper extends EntityMapper<User, UserEntity> {
}
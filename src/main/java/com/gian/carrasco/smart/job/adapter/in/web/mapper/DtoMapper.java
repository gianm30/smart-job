package com.gian.carrasco.smart.job.adapter.in.web.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.NullValueCheckStrategy;

public interface DtoMapper<Model, Dto> {
    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Model toModel(Dto dto);

    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Dto toDto(Model model);
}

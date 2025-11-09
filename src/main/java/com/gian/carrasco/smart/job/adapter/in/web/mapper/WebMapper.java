package com.gian.carrasco.smart.job.adapter.in.web.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.NullValueCheckStrategy;

public interface WebMapper<Model, Request, Response> {
    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Model toModel(Request request);

    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Response toResponse(Model model);
}

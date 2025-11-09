package com.gian.carrasco.smart.job.adapter.config;

import com.gian.carrasco.smart.job.application.component.UseCase;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(
 basePackages = "com.gian.carrasco.smart.job",
 includeFilters = @ComponentScan.Filter(
  type = FilterType.ANNOTATION,
  classes = UseCase.class
 ),
 useDefaultFilters = false
)
public class UseCaseConfig {
}

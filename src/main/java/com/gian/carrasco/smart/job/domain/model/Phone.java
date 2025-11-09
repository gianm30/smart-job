package com.gian.carrasco.smart.job.domain.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Data
public class Phone {
    private Long id;
    private String number;
    private String cityCode;
    private String contryCode;
    private User user;
}

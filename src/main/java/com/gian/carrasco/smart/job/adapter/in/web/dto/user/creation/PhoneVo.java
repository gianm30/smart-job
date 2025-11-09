package com.gian.carrasco.smart.job.adapter.in.web.dto.user.creation;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Data
public class PhoneVo {
 @NotBlank
 private String number;

 @NotBlank
 @JsonProperty("citycode")
 private String cityCode;

 @NotBlank
 @JsonProperty("contrycode")
 private String contryCode;
}

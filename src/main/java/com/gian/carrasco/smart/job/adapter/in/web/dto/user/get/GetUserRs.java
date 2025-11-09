package com.gian.carrasco.smart.job.adapter.in.web.dto.user.get;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Data
public class GetUserRs {
 private String id;
 private LocalDate created;
 private LocalDate modified;
 @JsonProperty("last_login")
 private LocalDate lastLogin;
 private String token;
 @JsonProperty("isactive")
 private Boolean active;
}

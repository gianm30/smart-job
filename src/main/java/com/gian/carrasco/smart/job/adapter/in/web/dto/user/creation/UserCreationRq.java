package com.gian.carrasco.smart.job.adapter.in.web.dto.user.creation;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Data
public class UserCreationRq {
 @NotBlank
 private String name;

 @NotBlank
 @Email
 private String email;

 @NotBlank
 private String password;

 @Valid
 @NotNull
 @Size(min = 1)
 private List<PhoneVo> phones;
}

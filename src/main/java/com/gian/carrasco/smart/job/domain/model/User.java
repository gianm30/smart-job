package com.gian.carrasco.smart.job.domain.model;

import java.time.LocalDateTime;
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
public class User {
 private String id;
 private String name;
 private String email;
 private String password;
 private String token;
 private boolean active;
 private LocalDateTime createdAt;
 private LocalDateTime updatedAt;
 private LocalDateTime lastLogin;
 private List<Phone> phones;
}

package com.gian.carrasco.smart.job.adapter.out.persistence.entity;

import com.gian.carrasco.smart.job.domain.util.StringUtil;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "user_")
@NoArgsConstructor
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder
@Data
public class UserEntity {
 @Id
 private String id;
 private String name;
 private String email;
 private String password;
 private String token;
 private Boolean active;

 @Column(name = "created_at")
 private LocalDateTime createdAt;

 @Column(name = "updated_at")
 private LocalDateTime updatedAt;

 @Column(name = "last_login")
 private LocalDateTime lastLogin;

 @OneToMany(mappedBy = "user")
 private List<PhoneEntity> phones;
}

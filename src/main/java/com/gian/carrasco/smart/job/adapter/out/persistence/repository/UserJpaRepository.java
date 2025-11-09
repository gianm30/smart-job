package com.gian.carrasco.smart.job.adapter.out.persistence.repository;

import com.gian.carrasco.smart.job.adapter.out.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepository extends JpaRepository<UserEntity, String> {
 boolean existsByEmail(String email);
}

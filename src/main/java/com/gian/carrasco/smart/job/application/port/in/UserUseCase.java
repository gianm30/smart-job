package com.gian.carrasco.smart.job.application.port.in;

import com.gian.carrasco.smart.job.domain.model.User;
import java.util.List;
import java.util.Optional;

public interface UserUseCase {
 Optional<User> create(User model);

 List<User> findAll();

 String generateTokenByEmail(String email);
}

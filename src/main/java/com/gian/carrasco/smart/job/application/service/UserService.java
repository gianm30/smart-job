package com.gian.carrasco.smart.job.application.service;

import com.gian.carrasco.smart.job.application.component.UseCase;
import com.gian.carrasco.smart.job.application.exception.UserExistsException;
import com.gian.carrasco.smart.job.application.port.in.UserUseCase;
import com.gian.carrasco.smart.job.application.port.out.UserRepository;
import com.gian.carrasco.smart.job.domain.model.User;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class UserService implements UserUseCase {
 private final UserRepository repository;

 @Override
 public Optional<User> create(User model) {
  if(repository.existsByEmail(model.getEmail())) {
   throw new UserExistsException();
  }

  model.setToken(generateTokenByEmail(model.getEmail()));

  return repository.create(model);
 }

 @Override
 public List<User> findAll() {
  return repository.findAll();
 }

 @Override
 public String generateTokenByEmail(String email) {
  return repository.generateTokenByEmail(email);
 }
}

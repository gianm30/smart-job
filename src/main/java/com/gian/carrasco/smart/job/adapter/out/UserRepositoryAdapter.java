package com.gian.carrasco.smart.job.adapter.out;

import com.gian.carrasco.smart.job.adapter.out.persistence.mapper.UserEntityMapper;
import com.gian.carrasco.smart.job.adapter.out.persistence.repository.UserJpaRepository;
import com.gian.carrasco.smart.job.adapter.out.persistence.util.HibernateUtils;
import com.gian.carrasco.smart.job.adapter.properties.JwtProperties;
import com.gian.carrasco.smart.job.application.port.out.UserRepository;
import com.gian.carrasco.smart.job.domain.model.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepository {
 private final UserEntityMapper mapper;
 private final UserJpaRepository repository;
 private final JwtProperties jwt;

 @Override
 public boolean existsByEmail(String email) {
  return repository.existsByEmail(email);
 }

 @Override
 public Optional<User> create(User model) {
  model.setId(UUID.randomUUID().toString());
  return Optional.of(model)
   .map(mapper::toEntity)
   .map(repository::save)
   .map(HibernateUtils::removeProxy)
   .map(mapper::toModel);
 }

 @Override
 public List<User> findAll() {
  return repository.findAll()
   .stream()
   .map(HibernateUtils::removeProxy)
   .map(mapper::toModel)
   .toList();
 }

 private Key getKey() {
  return Keys.hmacShaKeyFor(jwt.getKey().getBytes());
 }

 @Override
 public String generateTokenByEmail(String email) {
  var inicio = new Date();
  var expiracion = new Date(inicio.getTime() + jwt.getDuration());

  return Jwts.builder()
   .setSubject(email)
   .setIssuedAt(inicio)
   .setExpiration(expiracion)
   .signWith(getKey(), SignatureAlgorithm.HS256)
   .compact();
 }
}

package com.gian.carrasco.smart.job.adapter.in.web.rest;

import com.gian.carrasco.smart.job.adapter.in.web.dto.Response;
import com.gian.carrasco.smart.job.adapter.in.web.dto.user.creation.UserCreationRq;
import com.gian.carrasco.smart.job.adapter.in.web.dto.user.get.GetUserRs;
import com.gian.carrasco.smart.job.adapter.in.web.mapper.UserCreationWebMapper;
import com.gian.carrasco.smart.job.adapter.in.web.mapper.UserRetrieveWebMapper;
import com.gian.carrasco.smart.job.adapter.in.web.util.ResponseUtil;
import com.gian.carrasco.smart.job.application.exception.PasswordInvalidFormatException;
import com.gian.carrasco.smart.job.application.exception.UnexpectedException;
import com.gian.carrasco.smart.job.application.port.in.UserUseCase;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserRestController {
 private final UserUseCase service;
 private final UserCreationWebMapper creationMapper;
 private final UserRetrieveWebMapper userRetrieveMapper;

 @Value("${password.regexp}")
 private String passwordRegexp;

 @GetMapping
 public ResponseEntity<Response<List<GetUserRs>>> findUsers() {
  var data = service.findAll().stream()
   .map(userRetrieveMapper::toResponse)
   .toList();
  return ResponseUtil.ok(data);
 }

 @PostMapping
 public ResponseEntity<Response<GetUserRs>> create(
  @RequestBody @Valid UserCreationRq rq) {
  if(rq.getPassword().matches(passwordRegexp)) {
   var modelRq = creationMapper.toModel(rq);
   var modelRs = service.create(modelRq).orElseThrow(UnexpectedException::new);
   var rs = userRetrieveMapper.toResponse(modelRs);
   return ResponseUtil.created(rs);
  } else {
   log.error("password must match {}", passwordRegexp);
   return ResponseUtil.badRequest(PasswordInvalidFormatException::new);
  }
 }
}

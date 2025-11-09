package com.gian.carrasco.smart.job.adapter.in.web.util;

import com.gian.carrasco.smart.job.adapter.in.web.dto.Response;
import com.gian.carrasco.smart.job.application.exception.ExpectedException;
import java.util.List;
import java.util.function.Supplier;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ResponseUtil {
 public static <T> ResponseEntity<Response<T>> created(T response) {
  return ResponseEntity.status(HttpStatus.CREATED).body(Response.ok(response));
 }

 public static <T> ResponseEntity<Response<T>> unauthorized(String message) {
  return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
   .body(Response.error(message));
 }

 public static <T> ResponseEntity<Response<T>> ok() {
  return ResponseEntity.ok().build();
 }

 public static <T> ResponseEntity<Response<T>> badRequest(ExpectedException e) {
  return ResponseEntity.badRequest().body(Response.error(e.getMessage()));
 }

 public static <T> ResponseEntity<Response<T>> badRequest(Supplier<ExpectedException> e) {
  return ResponseEntity.badRequest().body(Response.error(e.get().getMessage()));
 }

 public static <T> ResponseEntity<Response<T>> badRequest(String message) {
  return ResponseEntity.badRequest().body(Response.error(message));
 }


 public static <T> ResponseEntity<Response<T>> ok(T response) {
  return ResponseEntity.ok(Response.ok(response));
 }
}
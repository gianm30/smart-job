package com.gian.carrasco.smart.job.adapter.in.web.dto;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(access = AccessLevel.PRIVATE)
@Data
public class Response<T> {
 private T data;
 private List<ErrorVo> errors;

 public static <T> Response<T> ok(T data) {
  return Response.<T>builder()
   .data(data)
   .errors(List.of())
   .build();
 }

 public static <T> Response<T> error(String ... errors) {
  var errorMessages = Stream.of(errors)
   .filter(Objects::nonNull)
   .map(ErrorVo::new)
   .toList();

  return Response.<T>builder()
   .errors(errorMessages)
   .build();
 }
}

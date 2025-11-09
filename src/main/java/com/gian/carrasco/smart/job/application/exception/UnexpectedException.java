package com.gian.carrasco.smart.job.application.exception;

import lombok.RequiredArgsConstructor;

public class UnexpectedException extends RuntimeException {
 private static final String DEFAULT_MESSAGE = "Error inesperado";

 public UnexpectedException() {
  super(DEFAULT_MESSAGE);
 }

 public UnexpectedException(String message) {
  super(message);
 }
}

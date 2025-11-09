package com.gian.carrasco.smart.job.adapter.in.web.exception;

import com.gian.carrasco.smart.job.application.exception.ExpectedException;

public class InvalidRequestException extends ExpectedException {
 private static final String MESSAGE = "Solicitud incorrecta";

 public InvalidRequestException() {
  super(MESSAGE);
 }
}

package com.gian.carrasco.smart.job.application.exception;

public class UserExistsException extends ExpectedException {
 private static final String MESSAGE = "El correo ya registrado";

 public UserExistsException() {
  super(MESSAGE);
 }
}

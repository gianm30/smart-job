package com.gian.carrasco.smart.job.application.exception;

public class PasswordInvalidFormatException extends ExpectedException {
 private static final String MESSAGE = "Clave no cumple el formato válido";

 public PasswordInvalidFormatException() {
  super(MESSAGE);
 }
}

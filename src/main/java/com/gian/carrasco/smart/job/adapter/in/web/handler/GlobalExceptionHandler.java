package com.gian.carrasco.smart.job.adapter.in.web.handler;

import com.gian.carrasco.smart.job.adapter.in.web.dto.Response;
import com.gian.carrasco.smart.job.adapter.in.web.exception.InvalidRequestException;
import com.gian.carrasco.smart.job.adapter.in.web.util.ResponseUtil;
import com.gian.carrasco.smart.job.application.exception.AuthenticationException;
import com.gian.carrasco.smart.job.application.exception.ExpectedException;
import jakarta.persistence.PersistenceException;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    private static final String ERROR_KEY = "error";
    private static final String GENERIC_ERROR = "¡Ocurrió un error";
    private static final String MISSING_BODY = "¡Request inválido!";
    private static final String MISSING_FIELDS_IN_BODY = "¡Solicitud incompleta!";

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Response<Void>> handle(MethodArgumentNotValidException e) {
        var error = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(x -> String.format("\"%s\": \"%s\"",
                        x.getField(), x.getDefaultMessage()))
                .collect(Collectors.joining(", ", "{", "}"));

        log.error(error);
        return ResponseUtil.badRequest(new InvalidRequestException());
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Response<Void>> handle(AuthenticationException e) {
        log.error(e.getMessage());
        return ResponseUtil.unauthorized(e.getMessage());
    }

    @ExceptionHandler(ExpectedException.class)
    public ResponseEntity<Response<Void>> handle(ExpectedException e) {
        log.error(e.getMessage());
        return ResponseUtil.badRequest(e.getMessage());
    }

    @ExceptionHandler(PersistenceException.class)
    public ResponseEntity<Map<String, String>> handle(PersistenceException e) {
        log.error(e.getMessage());
        return ResponseEntity.badRequest().body(getError(GENERIC_ERROR));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> handle(HttpMessageNotReadableException e) {
        log.error(e.getMessage());
        return ResponseEntity.badRequest().body(getError(MISSING_BODY));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, String>> handle(RuntimeException e) {
        log.error(e.getMessage(), e);
        return ResponseEntity.badRequest().body(getError(GENERIC_ERROR));
    }

    private <T> Map<String, T> getError(T data) {
        return Collections.singletonMap(ERROR_KEY, data);
    }
}
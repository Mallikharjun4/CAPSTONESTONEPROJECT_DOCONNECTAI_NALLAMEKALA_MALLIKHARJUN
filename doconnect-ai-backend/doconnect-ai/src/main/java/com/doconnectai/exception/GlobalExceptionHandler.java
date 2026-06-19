package com.doconnectai.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public Map<String, String> handleRuntimeException(
            RuntimeException ex) {

        Map<String, String> error =
                new HashMap<>();

        error.put("message", ex.getMessage());

        return error;
    }

    @ExceptionHandler(Exception.class)
    public Map<String, String> handleException(
            Exception ex) {

        Map<String, String> error =
                new HashMap<>();

        error.put("message",
                "Something went wrong");

        return error;
    }
}
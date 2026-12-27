package com.ducat.studentManagementSystem.Exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e) {
        Map<String, String> incorrectMap = new HashMap<>();

        List<FieldError> fieldErrorList = e.getBindingResult().getFieldErrors();
        System.out.println("incorrectList :" + fieldErrorList);

        for (FieldError fieldError : fieldErrorList)
            incorrectMap.put(fieldError.getField(), fieldError.getDefaultMessage());

        return new ResponseEntity<>(incorrectMap, HttpStatus.BAD_REQUEST);
    }
}

package com.example.payment.exception;

import com.example.payment.util.ApiResponse;
import org.springframework.cache.support.NullValue;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<Map<String, String>> handleValidationErrors(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        return new ApiResponse<>("Failed",HttpStatus.BAD_REQUEST.toString(),errors );
    //    return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

 //   SQLIntegrityConstraintViolationException
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public ApiResponse<Map<String, String>> handleNullPointerException(
           SQLIntegrityConstraintViolationException ex){
        Map<String, String> errors = new HashMap<>();
        errors.put("message", ex.getMessage());
        return new ApiResponse<>("Failed",HttpStatus.BAD_REQUEST.toString(),errors );
     //   return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}

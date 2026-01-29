package com.example.payment.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice
public class InvoiceException {



        private static final Logger log = LoggerFactory.getLogger(InvoiceException.class);

        @ExceptionHandler(Exception.class)
        public ResponseEntity<String> handleAll(Exception ex) {
            log.error("Unexpected error: ", ex);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Something went wrong");
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<String> handleValidation(MethodArgumentNotValidException ex) {
            String message = ex.getBindingResult().getFieldError().getDefaultMessage();
            log.warn("Validation failed: {}", message);
            return ResponseEntity.badRequest().body(message);
        }
    }



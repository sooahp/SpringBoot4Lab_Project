package com.inspirecamp7.myspringboot4labproject.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class DefaultExceptionAdvice {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorObject> handleBusinessException(BusinessException e) {
        ErrorObject error = new ErrorObject(e.getHttpStatus().value(), e.getMessage());
        return new ResponseEntity<>(error, e.getHttpStatus());
    }
}
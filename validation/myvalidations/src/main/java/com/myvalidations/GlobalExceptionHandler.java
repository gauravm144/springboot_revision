package com.myvalidations;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex){
        Map<String, String> errorMap = new HashMap<>();

        ex.getBindingResult()
        .getFieldErrors()
        .forEach(error ->
              errorMap.put(error.getField(), error.getDefaultMessage())
          );

        ApiError apiError=new ApiError( HttpStatus.BAD_REQUEST.value(),  "Validation failed",errorMap);
        return ResponseEntity.badRequest().body(apiError);
    }
}

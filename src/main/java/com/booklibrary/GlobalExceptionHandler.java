package com.booklibrary;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<String> exceptionHandler(BookNotFoundException ex)
    {
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handler(MethodArgumentNotValidException ex)
    {
        Map<String,String > errorRecord = new HashMap<>();
        ex.getBindingResult()
                .getAllErrors()
                .forEach(error ->{
                String fieldName = ((FieldError) error).getField();
                String msg = error.getDefaultMessage();
                errorRecord.put(fieldName,msg);
        });
        return new ResponseEntity<>(errorRecord,HttpStatus.BAD_REQUEST);
    }
}

package com.Gmart.User.Gmart;

import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>> methodhandler(MethodArgumentNotValidException ex)
    {
        Map<String,Object> errorhandler=new HashMap<>();
        ArrayList<String> message=new ArrayList<>();
        ex.getBindingResult().getFieldErrors().forEach(er->{
            message.add(er.getField()+":"+er.getDefaultMessage());
        });
        errorhandler.put("Timestamp",new Date());
        errorhandler.put("Status", HttpStatus.BAD_REQUEST.value());
        errorhandler.put("Error",message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorhandler);
    }
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String,Object>> constrainthandler(ConstraintViolationException ex)
    {
        Map<String,Object> errorhandler=new HashMap<>();
        ArrayList<String> message=new ArrayList<>();
        ex.getConstraintViolations().forEach(er->{
            message.add(er.getPropertyPath()+":"+er.getMessage());
        });
        errorhandler.put("Timestamp",new Date());
        errorhandler.put("Status", HttpStatus.BAD_REQUEST.value());
        errorhandler.put("Error",message);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorhandler);
    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> userExceptionHandler(UserNotFoundException ex)
    {
        ApiResponse<String> response=new ApiResponse<>("Failure","error",ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
    @ExceptionHandler(UserAlreadyExists.class)
    public ResponseEntity<ApiResponse<String>> userExistsHandler(UserAlreadyExists ex)
    {
        ApiResponse<String> response=new ApiResponse<>("Failure","error",ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}

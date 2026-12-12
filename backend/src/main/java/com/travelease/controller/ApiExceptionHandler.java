package com.travelease.controller;
import org.springframework.http.*;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestControllerAdvice
public class ApiExceptionHandler {
 @ExceptionHandler(Exception.class) public ResponseEntity<?> handle(Exception e){return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message",e.getMessage()==null?"Request failed":e.getMessage()));}
}

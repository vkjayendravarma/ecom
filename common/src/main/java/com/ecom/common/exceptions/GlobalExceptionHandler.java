package com.ecom.common.exceptions;

import com.ecom.common.dto.JsonHttpResponse;
import com.ecom.common.exceptions.httpExceptions.BadRequestException;
import com.ecom.common.exceptions.httpExceptions.BaseHttpException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseHttpException.class)
    public ResponseEntity<JsonHttpResponse> httpExceptionsHandler(BaseHttpException exception){
        return ResponseEntity.status(exception.getStatus()).body(JsonHttpResponse.builder()
                .status(exception.getStatusCode())
                .data(exception.getMessage())
                .build());
    }

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<JsonHttpResponse> handleValidationException(
//            MethodArgumentNotValidException ex) {
//
//        String message = ex.getBindingResult()
//                .getFieldErrors()
//                .stream()
//                .map(error -> error.getField() + ": " + error.getDefaultMessage())
//                .findFirst()
//                .orElse("Validation failed");
//
//        return ResponseEntity
//                .badRequest()
//                .body(JsonHttpResponse.builder()
//                        .status(400)
//                        .data(message)
//                        .build());
//    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<JsonHttpResponse> handleValidationException(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .findFirst()
                .orElse("Validation failed");

        return ResponseEntity
                .badRequest()
                .body(JsonHttpResponse.builder()
                        .status(400)
                        .data(message)
                        .build());
    }
}

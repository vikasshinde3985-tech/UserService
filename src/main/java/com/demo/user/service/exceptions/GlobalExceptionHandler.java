package com.demo.user.service.exceptions;

import com.demo.user.service.payload.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class GlobalExceptionHandler {

    public ResponseEntity<ApiResponse> handlerResourceNotFoundException(ResourceNotFoundException e) {

      String message = e.getMessage();
      ApiResponse apiResponse = ApiResponse.builder().message(message).success(true).status(String.valueOf(HttpStatus.NOT_FOUND)).build();
      return new ResponseEntity<ApiResponse>(apiResponse, HttpStatus.NOT_FOUND);

    }

}

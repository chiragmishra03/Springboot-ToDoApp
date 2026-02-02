package com.ToDoApp.utility.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtility<T> {

    public static <T> ResponseEntity<ApiResponse<T>> success(HttpStatus status, String message, T data) {
        ApiResponse<T> response = new ApiResponse<>(status.value(), message, data);
        return new ResponseEntity<>(response, status);
    }

    public static <T> ResponseEntity<ApiResponse<T>> failure(HttpStatus status, String message) {
        ApiResponse<T> response = new ApiResponse<>(status.value(), message, null);
        return new ResponseEntity<>(response, status);
    }
}

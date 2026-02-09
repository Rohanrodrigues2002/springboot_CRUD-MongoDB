package com.example.SpringMongoDB.Response_util;

import com.example.SpringMongoDB.enums.ResponseMessageEnum;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public class ResponseUtil {

    public static <T> ResponseEntity<ApiResponse<T>> success(ResponseMessageEnum responseMessageEnum, T data) {
        ApiResponse<T> apiResponse = ApiResponse.<T>builder()
                .success(true)
                .message(responseMessageEnum.getMessage())
                .data(data)
                .statusCode(responseMessageEnum.getStatus())
                .timestamp(java.time.LocalDateTime.now())
                .build();
        return ResponseEntity.ok(apiResponse);
    }

    public static <T> ResponseEntity<ApiResponse<T>> error(ResponseMessageEnum responseMessageEnum,T data) {
        ApiResponse<T> apiResponse = ApiResponse.<T>builder()
                .success(false)
                .message(responseMessageEnum.getMessage())
                .data(data)
                .statusCode(responseMessageEnum.getStatus())
                .timestamp(java.time.LocalDateTime.now())
                .build();
        return ResponseEntity.status(responseMessageEnum.getStatus()).body(apiResponse);
    }

    public static <T> ResponseEntity<ApiResponse<T>> error(ResponseMessageEnum responseEnum,
                                                           String customMessage) {
        ApiResponse<T> response = ApiResponse.<T>builder()
                .success(false)
                .message(customMessage)
                .data(null)
                .statusCode(responseEnum.getStatus())
                .timestamp(LocalDateTime.now())
                .build();
        return new ResponseEntity<>(response, HttpStatus.valueOf(responseEnum.getStatus()));
    }

}
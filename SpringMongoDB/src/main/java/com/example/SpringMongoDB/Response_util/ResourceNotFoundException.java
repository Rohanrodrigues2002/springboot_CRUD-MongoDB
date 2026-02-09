package com.example.SpringMongoDB.Response_util;
import com.example.SpringMongoDB.enums.ResponseMessageEnum;
import lombok.Getter;

@Getter
public class ResourceNotFoundException extends RuntimeException {

    private final ResponseMessageEnum responseEnum;
    public ResourceNotFoundException(String message) {
        super(message);
        this.responseEnum = ResponseMessageEnum.DOES_NOT_EXIST;
    }

}
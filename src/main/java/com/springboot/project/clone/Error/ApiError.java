package com.springboot.project.clone.Error;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.util.List;

public record ApiError(
        HttpStatus httpStatus,
        String message,
        Instant timeStamp,
        @JsonInclude(JsonInclude.Include.NON_NULL) List<ApiFieldError>apiFieldErrors) {
    public ApiError (
            HttpStatus httpStatus,
            String message
    ){
        this(httpStatus, message, Instant.now(),null);
    }

    public ApiError (
            HttpStatus httpStatus,
            String message,
            List<ApiFieldError>apiFieldErrors
    ){
        this(httpStatus, message, Instant.now(),apiFieldErrors);
    }
}

record ApiFieldError(
        String field,
        String message){}

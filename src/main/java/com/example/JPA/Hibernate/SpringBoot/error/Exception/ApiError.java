package com.example.JPA.Hibernate.SpringBoot.error.Exception;

import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@Data
public class ApiError {
    private String error;
    private LocalDateTime timestamp;
    private HttpStatus statusCode;

    ApiError(){
    }
    ApiError(String error,LocalDateTime localDateTime, HttpStatus statusCode){
        this.error = error;
        this.statusCode = statusCode;
        this.timestamp =localDateTime;
    }
    ApiError(LocalDateTime localDateTime){
        this.timestamp =localDateTime;
    }
}

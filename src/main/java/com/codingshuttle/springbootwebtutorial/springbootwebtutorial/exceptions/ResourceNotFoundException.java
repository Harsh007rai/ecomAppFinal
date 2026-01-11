package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.exceptions;

import com.codingshuttle.springbootwebtutorial.springbootwebtutorial.advices.ApiError;
import org.springframework.http.ResponseEntity;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

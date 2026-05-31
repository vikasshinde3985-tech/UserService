package com.demo.user.service.exceptions;

public class ResourceNotFoundException extends RuntimeException{


    public ResourceNotFoundException(String s) {
        super("Resource Not Found on Server !!");
    }

}

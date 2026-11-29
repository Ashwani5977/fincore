package com.ashwani.fincore.exception;

public class UserAlreadyExistsException extends RuntimeException{
    public UserAlreadyExistsException (String message) {
        super(message);
    }
}

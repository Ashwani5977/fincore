package com.ashwani.fincore.exception;

public class TransactionNotFoundException extends RuntimeException{
    public TransactionNotFoundException (String message) {
        super(message);
    }
}

package com.simple.account;

// Custom checked exception extending java.lang.Exception
public class InsufficientFundsException extends Exception {
    // Constructor with a custom error message
    public InsufficientFundsException(String message) {
        super(message);
    }
}
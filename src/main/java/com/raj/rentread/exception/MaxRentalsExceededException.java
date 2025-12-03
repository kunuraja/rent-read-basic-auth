package com.raj.rentread.exception;

public class MaxRentalsExceededException extends RuntimeException {
    public MaxRentalsExceededException(String message) {
        super(message);
    }
}



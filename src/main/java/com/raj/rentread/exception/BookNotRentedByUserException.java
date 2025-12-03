package com.raj.rentread.exception;

public class BookNotRentedByUserException extends RuntimeException {
    public BookNotRentedByUserException(String message) {
        super(message);
    }
}


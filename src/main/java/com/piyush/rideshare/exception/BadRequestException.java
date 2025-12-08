package com.piyush.rideshare.exception;

// We throw this for logic errors (e.g., trying to accept a ride that is already taken)
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
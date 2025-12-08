package com.piyush.rideshare.exception;

// We throw this when a Ride or User is missing from the DB
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}
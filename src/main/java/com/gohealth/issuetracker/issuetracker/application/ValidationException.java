package com.gohealth.issuetracker.issuetracker.application;

public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}

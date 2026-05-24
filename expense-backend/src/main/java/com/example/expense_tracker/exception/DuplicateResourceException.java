package com.example.expense_tracker.exception;

public class DuplicateResourceException
        extends RuntimeException {

    public DuplicateResourceException(
            String message) {

        super(message);
    }
}
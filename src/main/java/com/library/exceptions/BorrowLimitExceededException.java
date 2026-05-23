package com.library.exceptions;

public class BorrowLimitExceededException extends RuntimeException {
    public BorrowLimitExceededException() {}

    public BorrowLimitExceededException(String message) {
        super(message);
    }
}

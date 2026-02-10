package com.jazz.simosa.exception;

public class RecordNotUpdatedException extends RuntimeException {

    public RecordNotUpdatedException() {
        super();
    }

    public RecordNotUpdatedException(String message) {
        super(message);
    }

    public RecordNotUpdatedException(String message, Throwable cause) {
        super(message, cause);
    }
}
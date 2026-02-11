package com.jazz.simosa.exception;

public class EventPublishFailedException extends RuntimeException {

    public EventPublishFailedException() {
        super();
    }

    public EventPublishFailedException(String message) {
        super(message);
    }

    public EventPublishFailedException(String message, Throwable cause) {
        super(message, cause);
    }
}
package com.jazz.simosa.cqrs.model.enums;

public enum EventLogStatus {
    PENDING,
    PROCESSING,
    PROCESSED,
    COMPLETED,
    FAILED
}

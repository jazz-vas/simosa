package com.jazz.simosa.controller;

import com.jazz.simosa.dto.ApiResponse;
import com.jazz.simosa.exception.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<String>> handleValidationExceptions(MethodArgumentNotValidException ex, WebRequest request) {
        logger.warn("Validation error: ", ex);
        String errorMessage = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        ApiResponse<String> response = new ApiResponse<>("validation-error", "Validation failed: " + errorMessage);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiResponse<String>> handleIllegalArgumentException(IllegalArgumentException ex, WebRequest request) {
        logger.warn("Illegal argument: ", ex);
        ApiResponse<String> response = new ApiResponse<>("error", "Invalid argument: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiResponse<String>> handleRuntimeException(RuntimeException ex, WebRequest request) {
        logger.error("Runtime exception: ", ex);
        ApiResponse<String> response = new ApiResponse<>("error", "Runtime error: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(RecordNotFoundException.class)
    public ResponseEntity<ApiResponse<String>> handleRecordNotFoundException(RecordNotFoundException ex, WebRequest request) {
        logger.warn("Record not found: ", ex);
        ApiResponse<String> response = new ApiResponse<>("error", "Record not found: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EventPublishFailedException.class)
    public ResponseEntity<ApiResponse<String>> EventPublishFailedException(EventPublishFailedException ex, WebRequest request) {
        logger.error("Kafka event publish failed.", ex);
        ApiResponse<String> response = new ApiResponse<>("error", ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(RecordNotUpdatedException.class)
    public ResponseEntity<ApiResponse<String>> handleRecordNotUpdatedException(RecordNotUpdatedException ex, WebRequest request) {
        logger.error("Record not updated: ", ex);
        ApiResponse<String> response = new ApiResponse<>("error", "Record not updated: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(RecordAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<String>> handleRecordAlreadyExistsException(RecordAlreadyExistsException ex, WebRequest request) {
        logger.warn("Record already exists: ", ex);
        ApiResponse<String> response = new ApiResponse<>("error", "Record already exists: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(InvalidDataException.class)
    public ResponseEntity<ApiResponse<String>> handleInvalidDataException(InvalidDataException ex, WebRequest request) {
        logger.warn("Invalid data: ", ex);
        ApiResponse<String> response = new ApiResponse<>("error", "Invalid data: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handleAllExceptions(Exception ex, WebRequest request) {
        logger.error("Unexpected exception: ", ex);
        ApiResponse<String> response = new ApiResponse<>("error", "An unexpected error occurred: " + ex.getMessage());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
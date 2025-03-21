package com.exception;  // Defines the package for this global exception handler

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 *  Global Exception Handler
 * - This class catches and processes exceptions across the entire application.
 * - It ensures that meaningful and structured error messages are returned.
 */
@RestControllerAdvice  // Enables centralized exception handling for all controllers
public class GlobalExceptionHandler {

    /**
     *  Handles `BlogNotFoundException`
     * - This is triggered when a requested blog does not exist.
     * - Returns a structured error message with a `404 Not Found` status.
     */
    @ExceptionHandler(BlogNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleBlogNotFoundException(BlogNotFoundException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    /**
     *  Handles `CommentNotFoundException`
     * - This is triggered when a requested comment does not exist.
     * - Returns a structured error message with a `404 Not Found` status.
     */
    @ExceptionHandler(CommentNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleCommentNotFoundException(CommentNotFoundException ex) {
        Map<String, String> error = new HashMap<>();
        error.put("error", ex.getMessage());
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    /**
     *  Handles Validation Errors (`MethodArgumentNotValidException`)
     * - This occurs when input validation fails in request bodies.
     * - Extracts the specific field errors and returns them in a structured response.
     * - Example: If a field is missing or too short, this will return an appropriate error message.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();  // Gets the field with an error
            String errorMessage = error.getDefaultMessage();  // Gets the specific validation message
            errors.put(fieldName, errorMessage);
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }
}

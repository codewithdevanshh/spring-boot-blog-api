package com.exception;  // Defines the package for this custom exception

/**
 *  Custom Exception: Blog Not Found
 * - This exception is thrown when a blog with a given ID is not found in the database.
 * - It extends `RuntimeException`, meaning it's an unchecked exception.
 */
public class BlogNotFoundException extends RuntimeException {
    
    /**
     *  Constructor with Error Message
     * - This allows us to pass a custom error message when throwing this exception.
     * @param message The error message describing why the exception occurred.
     */
    public BlogNotFoundException(String message) {
        super(message);  // Calls the parent `RuntimeException` constructor
    }
}

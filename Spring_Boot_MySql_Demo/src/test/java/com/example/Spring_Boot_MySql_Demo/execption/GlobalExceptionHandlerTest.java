package com.example.Spring_Boot_MySql_Demo.execption;

import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void testHandleResourceNotFound() {
        ResourceNotFoundException ex = new ResourceNotFoundException("Not found");

        ResponseEntity<String> response = handler.handleResourceNotFound(ex);

        assertEquals(404, response.getStatusCode().value());
        assertEquals("Not found", response.getBody());
    }

    @Test
    void testHandleGeneralException() {
        Exception ex = new Exception("Something went wrong");

        ResponseEntity<String> response = handler.handleGeneralException(ex);

        assertEquals(500, response.getStatusCode().value());
        assertEquals("Internal server error: Something went wrong", response.getBody());
    }
}

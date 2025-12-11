package com.example.Spring_Boot_MySql_Demo.execption;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ResourceNotFoundExceptionTest {

    @Test
    void testMessageIsStored() {
        ResourceNotFoundException ex =
                new ResourceNotFoundException("Person not found");

        assertEquals("Person not found", ex.getMessage());
    }
}

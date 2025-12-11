package com.example.Spring_Boot_MySql_Demo.mapper;

import com.example.Spring_Boot_MySql_Demo.dto.PersonRequest;
import com.example.Spring_Boot_MySql_Demo.dto.PersonResponse;
import com.example.Spring_Boot_MySql_Demo.entity.Person;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class PersonMapperTest {

    @Test
    void testToEntity_withValidRequest() {
        PersonRequest req = new PersonRequest();
        req.setFirstName("John");
        req.setLastName("Doe");
        req.setEmail("john@example.com");
        req.setDateOfBirth(LocalDate.of(1990, 1, 1));

        Person p = PersonMapper.toEntity(req);

        assertNotNull(p);
        assertEquals("John", p.getFirstName());
        assertEquals("Doe", p.getLastName());
        assertEquals("john@example.com", p.getEmail());
        assertEquals(LocalDate.of(1990, 1, 1), p.getDateOfBirth());
    }

    @Test
    void testToEntity_withNullRequest() {
        Person p = PersonMapper.toEntity(null);
        assertNull(p);
    }

    @Test
    void testToResponse_withValidEntity() {
        Person p = new Person();
        p.setId(1L);
        p.setFirstName("Alice");
        p.setLastName("Smith");
        p.setEmail("alice@example.com");
        p.setDateOfBirth(LocalDate.of(1985, 5, 5));

        PersonResponse r = PersonMapper.toResponse(p);

        assertNotNull(r);
        assertEquals(1L, r.getId());
        assertEquals("Alice", r.getFirstName());
        assertEquals("Smith", r.getLastName());
        assertEquals("alice@example.com", r.getEmail());
        assertEquals(LocalDate.of(1985, 5, 5), r.getDateOfBirth());
    }

    @Test
    void testToResponse_withNullEntity() {
        PersonResponse r = PersonMapper.toResponse(null);
        assertNull(r);
    }
}

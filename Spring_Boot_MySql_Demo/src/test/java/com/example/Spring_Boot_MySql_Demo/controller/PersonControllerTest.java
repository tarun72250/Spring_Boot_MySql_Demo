package com.example.Spring_Boot_MySql_Demo.controller;

import com.example.Spring_Boot_MySql_Demo.dto.PersonRequest;
import com.example.Spring_Boot_MySql_Demo.dto.PersonResponse;
import com.example.Spring_Boot_MySql_Demo.service.PersonService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PersonController.class)
public class PersonControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean // injects a mock into Spring context
    private PersonService personService;

    @Autowired
    private ObjectMapper objectMapper;

    // CREATE
    @Test
    void testCreatePerson() throws Exception {

        PersonRequest request = new PersonRequest();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setEmail("john@mail.com");
        request.setDateOfBirth(LocalDate.of(2000, 1, 1));

        PersonResponse response = new PersonResponse();
        response.setId(1L);
        response.setFirstName("John");
        response.setLastName("Doe");
        response.setEmail("john@mail.com");
        response.setDateOfBirth(LocalDate.of(2000, 1, 1));

        Mockito.when(personService.createPerson(any(PersonRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/persons")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName").value("John"))
                .andExpect(jsonPath("$.email").value("john@mail.com"));
    }

    // GET BY ID
    @Test
    void testGetById() throws Exception {

        PersonResponse response = new PersonResponse();
        response.setId(1L);
        response.setFirstName("John");
        response.setLastName("Doe");
        response.setEmail("john@mail.com");
        response.setDateOfBirth(LocalDate.of(2000, 1, 1));

        Mockito.when(personService.getById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/persons/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John"));
    }

    // GET ALL
    @Test
    void testGetAllPersons() throws Exception {

        PersonResponse p1 = new PersonResponse(1L, "A", "B", "a@mail.com", LocalDate.now());
        PersonResponse p2 = new PersonResponse(2L, "C", "D", "c@mail.com", LocalDate.now());

        List<PersonResponse> list = Arrays.asList(p1, p2);

        Mockito.when(personService.getAllPersons()).thenReturn(list);

        mockMvc.perform(get("/api/persons"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2));
    }

    // UPDATE
    @Test
    void testUpdatePerson() throws Exception {
        PersonRequest request = new PersonRequest();
        request.setFirstName("John Updated");
        request.setLastName("Doe");
        request.setEmail("john@mail.com");
        request.setDateOfBirth(LocalDate.of(2000, 1, 1));

        PersonResponse response = new PersonResponse();
        response.setId(1L);
        response.setFirstName("John Updated");
        response.setLastName("Doe");
        response.setEmail("john@mail.com");
        response.setDateOfBirth(LocalDate.of(2000, 1, 1));

        Mockito.when(personService.update(eq(1L), any(PersonRequest.class))).thenReturn(response);

        mockMvc.perform(put("/api/persons/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName").value("John Updated"));
    }

    // DELETE
    @Test
    void testDeletePerson() throws Exception {

        mockMvc.perform(delete("/api/persons/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Person deleted successfully with id: 1"));
    }
}

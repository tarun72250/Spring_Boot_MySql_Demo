package com.example.Spring_Boot_MySql_Demo.service.impl;
import com.example.Spring_Boot_MySql_Demo.dto.PersonRequest;
import com.example.Spring_Boot_MySql_Demo.dto.PersonResponse;
import com.example.Spring_Boot_MySql_Demo.entity.Person;
import com.example.Spring_Boot_MySql_Demo.execption.ResourceNotFoundException;
import com.example.Spring_Boot_MySql_Demo.repository.PersonRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersonServiceImplTest {

    @Mock
    private PersonRepository personRepository;

    @InjectMocks
    private PersonServiceImpl personService;

    private Person person;
    private PersonRequest request;

    @BeforeEach
    void setUp() {
        person = new Person();
        person.setId(1L);
        person.setFirstName("John");
        person.setLastName("Doe");
        person.setEmail("john@mail.com");
        person.setDateOfBirth(LocalDate.of(2000, 1, 1));

        request = new PersonRequest();
        request.setFirstName("John");
        request.setLastName("Doe");
        request.setEmail("john@mail.com");
        request.setDateOfBirth(LocalDate.of(2000, 1, 1));
    }

    // ----------------------------------------------------------------------------------
    // TEST CREATE PERSON
    // ----------------------------------------------------------------------------------
    @Test
    void testCreatePerson() {

        when(personRepository.save(any(Person.class))).thenReturn(person);

        PersonResponse response = personService.createPerson(request);

        assertNotNull(response);
        assertEquals("John", response.getFirstName());
        verify(personRepository, times(1)).save(any(Person.class));
    }

    // ----------------------------------------------------------------------------------
    // TEST GET BY ID (SUCCESS)
    // ----------------------------------------------------------------------------------
    @Test
    void testGetPersonById() {
        when(personRepository.findById(1L)).thenReturn(Optional.of(person));

        PersonResponse response = personService.getById(1L);

        assertEquals("John", response.getFirstName());
        verify(personRepository, times(1)).findById(1L);
    }

    // ----------------------------------------------------------------------------------
    // TEST GET BY ID (NOT FOUND)
    // ----------------------------------------------------------------------------------
    @Test
    void testGetById_NotFound() {
        when(personRepository.findById(5L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> personService.getById(5L));
    }

    // ----------------------------------------------------------------------------------
    // TEST GET ALL PERSONS
    // ----------------------------------------------------------------------------------
    @Test
    void testGetAllPersons() {
        Person p2 = new Person();
        p2.setId(2L);
        p2.setFirstName("A");
        p2.setLastName("B");
        p2.setEmail("a@mail.com");
        p2.setDateOfBirth(LocalDate.now());

        when(personRepository.findAll()).thenReturn(Arrays.asList(person, p2));

        List<PersonResponse> list = personService.getAllPersons();

        assertEquals(2, list.size());
    }

    // ----------------------------------------------------------------------------------
    // TEST UPDATE (SUCCESS)
    // ----------------------------------------------------------------------------------
    @Test
    void testUpdatePerson() {

        when(personRepository.findById(1L)).thenReturn(Optional.of(person));
        when(personRepository.save(any(Person.class))).thenReturn(person);

        PersonResponse response = personService.update(1L, request);

        assertEquals("John", response.getFirstName());
        verify(personRepository, times(1)).save(any(Person.class));
    }

    // ----------------------------------------------------------------------------------
    // TEST UPDATE (NOT FOUND)
    // ----------------------------------------------------------------------------------
    @Test
    void testUpdate_NotFound() {
        when(personRepository.findById(7L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> personService.update(7L, request));
    }

    // ----------------------------------------------------------------------------------
    // TEST DELETE (SUCCESS)
    // ----------------------------------------------------------------------------------
    @Test
    void testDeletePerson() {

        when(personRepository.findById(1L)).thenReturn(Optional.of(person));

        String msg = personService.delete(1L);

        assertEquals("Person deleted successfully with id :1", msg);
        verify(personRepository, times(1)).delete(any(Person.class));
    }

    // ----------------------------------------------------------------------------------
    // TEST DELETE (NOT FOUND)
    // ----------------------------------------------------------------------------------
    @Test
    void testDelete_NotFound() {
        when(personRepository.findById(10L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> personService.delete(10L));
    }
}

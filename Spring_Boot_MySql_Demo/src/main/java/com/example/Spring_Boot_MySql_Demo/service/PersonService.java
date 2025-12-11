package com.example.Spring_Boot_MySql_Demo.service;

import com.example.Spring_Boot_MySql_Demo.dto.PersonRequest;
import com.example.Spring_Boot_MySql_Demo.dto.PersonResponse;

import java.util.List;

public interface PersonService {

    PersonResponse createPerson(PersonRequest request);
    PersonResponse getById(Long id);
    List<PersonResponse> getAllPersons();
    PersonResponse update(Long id , PersonRequest request);
    String delete(Long id);
}

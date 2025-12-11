package com.example.Spring_Boot_MySql_Demo.service.impl;

import com.example.Spring_Boot_MySql_Demo.dto.PersonRequest;
import com.example.Spring_Boot_MySql_Demo.dto.PersonResponse;
import com.example.Spring_Boot_MySql_Demo.entity.Person;
import com.example.Spring_Boot_MySql_Demo.execption.ResourceNotFoundException;
import com.example.Spring_Boot_MySql_Demo.repository.PersonRepository;
import com.example.Spring_Boot_MySql_Demo.service.PersonService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Autowired
    public PersonServiceImpl( PersonRepository personRepository){
        this.personRepository = personRepository;
    }

    // ----------------------------------------------------------------------------------
    // CREATE PERSON
    // ----------------------------------------------------------------------------------
    @Override
    public PersonResponse createPerson(PersonRequest request) {
        Person p = new Person();
        p.setFirstName(request.getFirstName());
        p.setLastName(request.getLastName());
        p.setEmail(request.getEmail());
        p.setDateOfBirth(request.getDateOfBirth());

        Person savedPerson = personRepository.save(p);
        return mapToResponse(savedPerson);
    }

    @Override
    public PersonResponse getById(Long id) {
       Person person = personRepository.findById(id).
               orElseThrow(()-> new ResourceNotFoundException("Person not found with id: " + id));
       return mapToResponse(person);
    }

    @Override
    public List<PersonResponse> getAllPersons() {
        return personRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ----------------------------------------------------------------------------------
    // UPDATE PERSON
    // ----------------------------------------------------------------------------------
    @Override
    public PersonResponse update(Long id, PersonRequest request) {
        Person person = personRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Person not found with id: " + id));

        person.setFirstName(request.getFirstName());
        person.setLastName(request.getLastName());
        person.setEmail(request.getEmail());
        person.setDateOfBirth(request.getDateOfBirth());

        Person updatePerson = personRepository.save(person);
        return mapToResponse(updatePerson);
    }

    // ----------------------------------------------------------------------------------
    // DELETE PERSON
    // ----------------------------------------------------------------------------------
    @Override
    public String delete(Long id) {
            Person person = personRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Person not found with id: " + id));
            personRepository.delete(person);
        return "Person deleted successfully with id :"+id;
    }

    // ----------------------------------------------------------------------------------
    // PRIVATE HELPER METHOD (DTO MAPPING)
    // ----------------------------------------------------------------------------------
    private PersonResponse mapToResponse(Person person){
        PersonResponse response = new PersonResponse();
        response.setId(person.getId());
        response.setFirstName(person.getFirstName());
        response.setLastName(person.getLastName());
        response.setEmail(person.getEmail());
        response.setDateOfBirth(person.getDateOfBirth());
        return response;
    }
}

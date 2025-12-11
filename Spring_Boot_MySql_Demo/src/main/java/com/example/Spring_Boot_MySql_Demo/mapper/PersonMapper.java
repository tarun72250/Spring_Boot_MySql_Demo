package com.example.Spring_Boot_MySql_Demo.mapper;
import com.example.Spring_Boot_MySql_Demo.dto.PersonRequest;
import com.example.Spring_Boot_MySql_Demo.dto.PersonResponse;
import com.example.Spring_Boot_MySql_Demo.entity.Person;

public class PersonMapper {

    private PersonMapper() {
    }

    public static Person toEntity(PersonRequest req) {
        if (req == null) return null;
        Person p = new Person();
        p.setFirstName(req.getFirstName());
        p.setLastName(req.getLastName());
        p.setEmail(req.getEmail());
        p.setDateOfBirth(req.getDateOfBirth());
        return p;
    }

    public static PersonResponse toResponse(Person p) {
        if(p == null) return null;
        PersonResponse r = new PersonResponse();
        r.setId(p.getId());
        r.setFirstName(p.getFirstName());
        r.setLastName(p.getLastName());
        r.setEmail(p.getEmail());
        r.setDateOfBirth(p.getDateOfBirth());
        return r;
    }
}

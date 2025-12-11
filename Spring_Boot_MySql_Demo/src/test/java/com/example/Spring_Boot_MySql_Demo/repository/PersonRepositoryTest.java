package com.example.Spring_Boot_MySql_Demo.repository;

import com.example.Spring_Boot_MySql_Demo.entity.Person;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class PersonRepositoryTest {

    @Autowired
    private PersonRepository personRepository;


    @BeforeEach
    void clearDb() {
        personRepository.deleteAll();
    }


    // Helper method to create Person
    private Person buildPerson(String fn, String ln, String email) {
        Person p = new Person();
        p.setFirstName(fn);
        p.setLastName(ln);
        p.setEmail(email);
        p.setDateOfBirth(LocalDate.of(2000, 1, 1));
        return p;
    }

    // --------------------------------------------------------------------------------------
    @Test
    @DisplayName("Test save()")
    void testSavePerson() {
        Person p = buildPerson("John", "Doe", "john@mail.com");

        Person saved = personRepository.save(p);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getEmail()).isEqualTo("john@mail.com");
    }

    // --------------------------------------------------------------------------------------
    @Test
    @DisplayName("Test findById()")
    void testFindById() {
        Person p = buildPerson("John", "Doe", "john@mail.com");
        Person saved = personRepository.save(p);

        Optional<Person> found = personRepository.findById(saved.getId());

        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("john@mail.com");
    }

    // --------------------------------------------------------------------------------------
    @Test
    @DisplayName("Test findByEmail()")
    void testFindByEmail() {
        Person p = buildPerson("John", "Doe", "john@mail.com");
        personRepository.save(p);

        Optional<Person> result = personRepository.findByEmail("john@mail.com");

        assertThat(result).isPresent();
        assertThat(result.get().getFirstName()).isEqualTo("John");
    }

    // --------------------------------------------------------------------------------------
    @Test
    @DisplayName("Test existsByEmail()")
    void testExistsByEmail() {
        Person p = buildPerson("John", "Doe", "john@mail.com");
        personRepository.save(p);

        boolean exists = personRepository.existsByEmail("john@mail.com");

        assertThat(exists).isTrue();
    }

    // --------------------------------------------------------------------------------------
    @Test
    @DisplayName("Test findAll()")
    void testFindAll() {
        Person p1 = buildPerson("A", "B", "a@mail.com");
        Person p2 = buildPerson("C", "D", "c@mail.com");

        personRepository.save(p1);
        personRepository.save(p2);

        List<Person> all = personRepository.findAll();

        assertThat(all.size()).isEqualTo(2);
    }

    // --------------------------------------------------------------------------------------
    @Test
    @DisplayName("Test delete()")
    void testDeletePerson() {
        Person p = buildPerson("John", "Doe", "john@mail.com");
        Person saved = personRepository.save(p);

        personRepository.delete(saved);

        Optional<Person> found = personRepository.findById(saved.getId());

        assertThat(found).isNotPresent();
    }
}

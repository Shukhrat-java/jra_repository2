package com.example.jpaproject.controller;

import com.example.jpaproject.entity.Person;
import com.example.jpaproject.entity.PersonId;
import com.example.jpaproject.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonController {

    private final PersonRepository personRepository;

    @Autowired
    public PersonController(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    // 1. Метод из предыдущего задания: поиск по городу
    @GetMapping("/by-city")
    public ResponseEntity<List<Person>> getPersonsByCity(@RequestParam String city) {
        List<Person> persons = personRepository.findByCityOfLiving(city);
        return ResponseEntity.ok(persons);
    }

    // 2. Новый метод: поиск по возрасту (меньше указанного)
    @GetMapping("/by-age-less-than")
    public ResponseEntity<List<Person>> getPersonsByAgeLessThan(@RequestParam Integer age) {
        List<Person> persons = personRepository.findByAgeLessThanOrderByAgeAsc(age);
        return ResponseEntity.ok(persons);
    }

    // 3. Новый метод: поиск по имени и фамилии (возвращает Optional)
    @GetMapping("/by-name-surname")
    public ResponseEntity<?> getPersonByNameAndSurname(
            @RequestParam String name,
            @RequestParam String surname) {
        Optional<Person> person = personRepository.findByNameAndSurname(name, surname);

        if (person.isPresent()) {
            return ResponseEntity.ok(person.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Person not found with name: " + name + " and surname: " + surname);
        }
    }

    // CRUD операции

    // Получить всех пользователей
    @GetMapping
    public ResponseEntity<List<Person>> getAllPersons() {
        List<Person> persons = personRepository.findAll();
        return ResponseEntity.ok(persons);
    }

    // Получить пользователя по составному ключу
    @GetMapping("/{name}/{surname}/{age}")
    public ResponseEntity<?> getPersonById(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable Integer age) {

        PersonId id = new PersonId(name, surname, age);
        Optional<Person> person = personRepository.findById(id);

        if (person.isPresent()) {
            return ResponseEntity.ok(person.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Person not found with ID: " + name + " " + surname + " " + age);
        }
    }

    // Создать нового пользователя
    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        Person savedPerson = personRepository.save(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPerson);
    }

    // Обновить пользователя
    @PutMapping("/{name}/{surname}/{age}")
    public ResponseEntity<?> updatePerson(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable Integer age,
            @RequestBody Person personDetails) {

        PersonId id = new PersonId(name, surname, age);

        if (!personRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Person not found with ID: " + name + " " + surname + " " + age);
        }

        // Обновляем поля
        personDetails.setName(name);
        personDetails.setSurname(surname);
        personDetails.setAge(age);

        Person updatedPerson = personRepository.save(personDetails);
        return ResponseEntity.ok(updatedPerson);
    }

    // Удалить пользователя
    @DeleteMapping("/{name}/{surname}/{age}")
    public ResponseEntity<?> deletePerson(
            @PathVariable String name,
            @PathVariable String surname,
            @PathVariable Integer age) {

        PersonId id = new PersonId(name, surname, age);

        if (!personRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Person not found with ID: " + name + " " + surname + " " + age);
        }

        personRepository.deleteById(id);
        return ResponseEntity.ok("Person deleted successfully");
    }

    // Тестовый endpoint
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("JPA Repository Project is running!");
    }
}
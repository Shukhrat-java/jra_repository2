package com.example.jpaproject.repository;

import com.example.jpaproject.entity.Person;
import com.example.jpaproject.entity.PersonId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, PersonId> {

    // 1. Метод по заданию: поиск по городу (city)
    List<Person> findByCityOfLiving(String city);

    // 2. Метод по заданию: поиск по возрасту с сортировкой
    List<Person> findByAgeLessThanOrderByAgeAsc(Integer age);

    // 3. Метод по заданию: поиск по имени и фамилии (возвращает Optional)
    @Query("SELECT p FROM Person p WHERE p.name = :name AND p.surname = :surname")
    Optional<Person> findByNameAndSurname(@Param("name") String name, @Param("surname") String surname);

    // Дополнительные методы для CRUD операций
    // findAll(), findById(), save(), deleteById() и другие уже есть в JpaRepository

    // Дополнительный метод: поиск по имени
    List<Person> findByName(String name);

    // Дополнительный метод: поиск по фамилии
    List<Person> findBySurname(String surname);

    // Дополнительный метод: поиск по городу и возрасту
    List<Person> findByCityOfLivingAndAgeGreaterThan(String city, Integer age);
}
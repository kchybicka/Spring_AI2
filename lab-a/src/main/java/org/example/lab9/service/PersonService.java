package org.example.lab9.service;

import org.example.lab9.model.Person;
import org.springframework.stereotype.Service;
import org.springframework.context.annotation.Scope;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Service
public class PersonService {
    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Jan", "Kowalski"));
        people.add(new Person("Maria", "Nowak"));
    }

    public List<Person> getPeople() {
        return people;
    }

    public Person getPerson(int id) {
        if (id >= 0 && id < people.size()) {
            return people.get(id);
        }
        return null;
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public boolean setPerson(int id, Person person) {
        if (id >= 0 && id < people.size()) {
            people.set(id, person);
            return true;
        }
        return false;
    }

    public boolean removePerson(int id) {
        if (id >= 0 && id < people.size()) {
            people.remove(id);
            return true;
        }
        return false;
    }
}
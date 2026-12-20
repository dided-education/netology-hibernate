package persons.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import persons.entity.Person;
import persons.repository.PersonsRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PersonsService {

    private PersonsRepository repository;

    @Autowired
    public PersonsService(
            PersonsRepository repository
    ) {
        this.repository = repository;
    }

    public List<Person> getPersonsByCity(String city) {
        return repository.getPersonsByCity(city);
    }

    public List<Person> getPersonsInfo(String name, String surname, Integer age) {
        return repository.getPersonsInfo(name, surname, age);
    }

    public List<Person> getPersonsByAgeLessThan(int age) {
        return repository.getPersonsByAgeLessThan(age);
    }

    public Optional<Person> getPersonByNameAndSurname(String name, String surname) {
        return repository.getPersonByNameAndSurname(name, surname);
    }
}

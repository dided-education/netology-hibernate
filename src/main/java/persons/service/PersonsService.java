package persons.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import persons.entity.Person;
import persons.repository.PersonsRepository;

import java.util.List;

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
}

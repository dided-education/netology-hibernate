package persons.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import persons.entity.Person;
import persons.service.PersonsService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/persons")
public class PersonsController {

    private PersonsService service;

    @Autowired
    public PersonsController(
            PersonsService service
    ) {
        this.service = service;
    }

    @GetMapping("/info")
    public List<Person> getPersonsInfo(
            @RequestParam(value = "name", required = false) String name,
            @RequestParam(value = "surname", required = false) String surname,
            @RequestParam(value = "age", required = false) Integer age
    ) {
        return service.getPersonsInfo(name, surname, age);
    }

    @GetMapping("/by-city")
    public List<Person> getPersonsByCity(
            @RequestParam(value = "city", required = false) String city
    ) {
        return service.getPersonsByCity(city);
    }

    @GetMapping("/by-age")
    public List<Person> getPersonsByAgeLessThan(
            @RequestParam("age") int age
    ) {
        return service.getPersonsByAgeLessThan(age);
    }

    @GetMapping("/by-name")
    public Optional<Person> getPersonByNameAndSurname(
            @RequestParam("name") String name,
            @RequestParam("surname") String surname
    ) {
        return service.getPersonByNameAndSurname(name, surname);
    }
}

package persons.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import persons.entity.Person;
import persons.service.PersonsService;

import java.util.List;

@RestController
public class PersonsController {

    private PersonsService service;

    @Autowired
    public PersonsController(
            PersonsService service
    ) {
        this.service = service;
    }

    @GetMapping("/persons/by-city")
    public List<Person> getPersonsByCity(
            @RequestParam(value = "city", required = false) String city
    ) {
        return service.getPersonsByCity(city);
    }
}

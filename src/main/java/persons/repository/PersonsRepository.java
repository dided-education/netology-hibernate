package persons.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import persons.entity.Person;

import java.util.List;

@Repository
public class PersonsRepository {

    @PersistenceContext
    EntityManager entityManager;

    public List<Person> getPersonsByCity(String city) {
        String jpql = """
                SELECT 
                    Person
                FROM Person
                WHERE
                    Person.cityOfLiving = :city
                """;

        return entityManager.createQuery(jpql, Person.class)
                .setParameter("city", city)
                .getResultList();
    }
}

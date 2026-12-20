package persons.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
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
                    p
                FROM Person p
                WHERE
                    p.cityOfLiving = :city
                """;

        return entityManager.createQuery(jpql, Person.class)
                .setParameter("city", city)
                .getResultList();
    }
}

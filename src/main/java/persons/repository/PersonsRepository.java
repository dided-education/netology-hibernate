package persons.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import persons.entity.Person;
import persons.entity.PersonKey;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonsRepository extends JpaRepository<Person, PersonKey> {

    @Query("""
            SELECT
                 p
            FROM Person p
            WHERE (:name IS NULL OR p.key.name = :name)
              AND (:surname IS NULL OR p.key.surname = :surname)
              AND (:age IS NULL OR p.key.age = :age)
            """)
    List<Person> getPersonsInfo(
            @Param("name") String name,
            @Param("surname") String surname,
            @Param("age") Integer age
    );

    @Query("""
            SELECT
                p
            FROM Person p
            WHERE
                p.cityOfLiving = :city
            """)
    List<Person> getPersonsByCity(
            @Param("city") String city
    );

    @Query("""
            SELECT
                p
            FROM Person p
            WHERE
                p.key.age < :age
            ORDER BY
                p.key.age ASC
            """)
    List<Person> getPersonsByAgeLessThan(
            @Param("age") int age
    );

    @Query("""
            SELECT
                p
            FROM Person p
            WHERE
                p.key.name = :name
                AND p.key.surname = :surname
            """)
    Optional<Person> getPersonByNameAndSurname(
            @Param("name") String name,
            @Param("surname") String surname
    );
}

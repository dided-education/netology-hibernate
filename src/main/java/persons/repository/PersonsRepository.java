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

    @Query(value = """
            SELECT
                name,
                surname,
                age,
                phone_number,
                city_of_living
            FROM netology_hibernate.persons
            WHERE (CAST(:name AS varchar) IS NULL OR name = :name)
              AND (CAST(:surname AS varchar) IS NULL OR surname = :surname)
              AND (CAST(:age AS integer) IS NULL OR age = :age)
            """, nativeQuery = true)
    List<Person> getPersonsInfo(
            @Param("name") String name,
            @Param("surname") String surname,
            @Param("age") Integer age
    );

    @Query(value = """
            SELECT
                name,
                surname,
                age,
                phone_number,
                city_of_living
            FROM netology_hibernate.persons
            WHERE
                city_of_living = :city
            """, nativeQuery = true)
    List<Person> getPersonsByCity(
            @Param("city") String city
    );

    @Query(value = """
            SELECT
                name,
                surname,
                age,
                phone_number,
                city_of_living
            FROM netology_hibernate.persons
            WHERE
                age < :age
            ORDER BY
                age ASC
            """, nativeQuery = true)
    List<Person> getPersonsByAgeLessThan(
            @Param("age") int age
    );

    @Query(value = """
            SELECT
                name,
                surname,
                age,
                phone_number,
                city_of_living
            FROM netology_hibernate.persons
            WHERE
                name = :name
                AND surname = :surname
            """, nativeQuery = true)
    Optional<Person> getPersonByNameAndSurname(
            @Param("name") String name,
            @Param("surname") String surname
    );
}

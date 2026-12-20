package persons.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "persons", schema = "netology_hibernate")
public class Person implements Serializable {

    @EmbeddedId
    private PersonKey key;

    @Column(name = "phone_number")
    private Long phoneNumber;

    @Column(name = "city_of_living")
    private String cityOfLiving;

    public Person() {}

    public Person(PersonKey key, long phoneNumber, String cityOfLiving) {
        this.key = key;
        this.phoneNumber = phoneNumber;
        this.cityOfLiving = cityOfLiving;
    }

    public PersonKey getKey() {
        return key;
    }

    public void setKey(PersonKey key) {
        this.key = key;
    }

    public Long getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getCityOfLiving() {
        return cityOfLiving;
    }

    public void setCityOfLiving(String cityOfLiving) {
        this.cityOfLiving = cityOfLiving;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return phoneNumber == person.phoneNumber && Objects.equals(key, person.key) && Objects.equals(cityOfLiving, person.cityOfLiving);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, phoneNumber, cityOfLiving);
    }

    @Override
    public String toString() {
        return "Person{" +
                "key=" + key +
                ", phoneNumber=" + phoneNumber +
                ", cityOfLiving='" + cityOfLiving + '\'' +
                '}';
    }
}

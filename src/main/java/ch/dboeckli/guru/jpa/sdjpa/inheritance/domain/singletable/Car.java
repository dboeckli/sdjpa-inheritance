package ch.dboeckli.guru.jpa.sdjpa.inheritance.domain.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@DiscriminatorValue("CAR")
@ToString
@Getter
@Setter
@SuppressWarnings("java:S2160")
public class Car extends Vehicle {

    private String trimLevel;

}

package ch.dboeckli.guru.jpa.sdjpa.inheritance.domain.singletable;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@DiscriminatorValue("TRUCK")
@ToString
@Getter
@Setter
@SuppressWarnings("java:S2160")
public class Truck extends Vehicle {

    private Integer payload;

}

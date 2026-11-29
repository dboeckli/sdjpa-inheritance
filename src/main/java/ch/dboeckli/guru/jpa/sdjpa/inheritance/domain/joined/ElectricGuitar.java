package ch.dboeckli.guru.jpa.sdjpa.inheritance.domain.joined;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@ToString
@Getter
@Setter
@SuppressWarnings("java:S2160")
public class ElectricGuitar extends Guitar {

    private Integer numberOfPickups;

}

package ch.dboeckli.guru.jpa.sdjpa.inheritance.domain.singletable;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class VehicleEqualsHashCodeTest {

    @Test
    void equalsAndHashCodeFollowContract() {
        Car car = new Car();
        car.setId(1L);

        Car sameId = new Car();
        sameId.setId(1L);

        Car otherId = new Car();
        otherId.setId(2L);

        Truck truck = new Truck();
        truck.setId(1L);

        assertEquals(car, car);
        assertNotEquals(car, new Object());
        assertEquals(car, sameId);
        assertEquals(car.hashCode(), sameId.hashCode());
        assertNotEquals(car, otherId);
        assertNotEquals(car, truck);
    }

    @Test
    void equalsReturnsFalseWhenIdIsNull() {
        assertNotEquals(new Car(), new Car());
    }

}

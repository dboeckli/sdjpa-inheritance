package ch.dboeckli.guru.jpa.sdjpa.inheritance.domain.tableperclass;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class MammalEqualsHashCodeTest {

    @Test
    void equalsAndHashCodeFollowContract() {
        Dog dog = new Dog();
        dog.setId(1L);

        Dog sameId = new Dog();
        sameId.setId(1L);

        Dog otherId = new Dog();
        otherId.setId(2L);

        Dolphin dolphin = new Dolphin();
        dolphin.setId(1L);

        assertEquals(dog, dog);
        assertNotEquals(dog, new Object());
        assertEquals(dog, sameId);
        assertEquals(dog.hashCode(), sameId.hashCode());
        assertNotEquals(dog, otherId);
        assertNotEquals(dog, dolphin);
    }

    @Test
    void equalsReturnsFalseWhenIdIsNull() {
        assertNotEquals(new Dog(), new Dog());
    }

}

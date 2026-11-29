package ch.dboeckli.guru.jpa.sdjpa.inheritance.domain.joined;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class InstrumentEqualsHashCodeTest {

    @Test
    void equalsAndHashCodeFollowContract() {
        Piano piano = new Piano();
        piano.setId(1L);

        Piano sameId = new Piano();
        sameId.setId(1L);

        Piano otherId = new Piano();
        otherId.setId(2L);

        ElectricGuitar guitar = new ElectricGuitar();
        guitar.setId(1L);

        assertEquals(piano, piano);
        assertNotEquals(piano, new Object());
        assertEquals(piano, sameId);
        assertEquals(piano.hashCode(), sameId.hashCode());
        assertNotEquals(piano, otherId);
        assertNotEquals(piano, guitar);
    }

    @Test
    void equalsReturnsFalseWhenIdIsNull() {
        assertNotEquals(new Piano(), new Piano());
    }

}

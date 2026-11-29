package ch.dboeckli.guru.jpa.sdjpa.inheritance.domain.mappedsuperclass;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class BaseEntityEqualsHashCodeTest {

    @Test
    void equalsAndHashCodeFollowContract() {
        OrderHeader header = new OrderHeader();
        header.setId(1L);

        OrderHeader sameId = new OrderHeader();
        sameId.setId(1L);

        OrderHeader otherId = new OrderHeader();
        otherId.setId(2L);

        assertEquals(header, header);
        assertNotEquals(header, new Object());
        assertEquals(header, sameId);
        assertEquals(header.hashCode(), sameId.hashCode());
        assertNotEquals(header, otherId);
        assertNotEquals(header, new OtherBaseEntity(1L));
    }

    @Test
    void equalsReturnsFalseWhenIdIsNull() {
        assertNotEquals(new OrderHeader(), new OrderHeader());
    }

    private static class OtherBaseEntity extends BaseEntity {

        OtherBaseEntity(Long id) {
            setId(id);
        }

    }

}

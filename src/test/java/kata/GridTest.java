package kata;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GridTest {

    @Test
    public void wrap_positionInsideGrid_staysUnchanged() {
        Grid testee = new Grid(5, 5);
        final var expected = new Position(2, 3);

        final var actual = testee.wrap(new Position(2, 3));

        assertEquals(expected, actual);
    }

    @Test
    public void wrap_positionOutsideGrid_wrapsCorrectly() {
        Grid testee = new Grid(5, 5);
        final var expected = new Position(-5, 5);

        final var actual = testee.wrap(new Position(6, 5));

        assertEquals(expected, actual);
    }

    @Test
    public void wrap_positionOutsideGrid_wrapsCorrectly2() {
        Grid testee = new Grid(5, 5);
        final var expected = new Position(5, 5);

        final var actual = testee.wrap(new Position(-6, -6));

        assertEquals(expected, actual);
    }
}

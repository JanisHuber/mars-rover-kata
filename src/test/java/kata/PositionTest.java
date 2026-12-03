package kata;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    public void plus_stepEast_IncreasesX() {
        Position testee = new Position(0, 0);
        final var expected = new Position(1, 0);

        final var actual = testee.plus(new Step(1, 0));

        assertEquals(expected, actual);
    }

    @Test
    public void plus_stepNorth_IncreasesY() {
        Position testee = new Position(0, 0);
        final var expected = new Position(0, 1);

        final var actual = testee.plus(new Step(0, 1));

        assertEquals(expected, actual);
    }

    @Test
    public void plus_fromNonOriginPosition_AddsStepToCurrentCoordinates() {
        Position testee = new Position(2, 3);
        final var expected = new Position(1, 5);

        final var actual = testee.plus(new Step(-1, 2));

        assertEquals(expected, actual);
    }

    @Test
    public void plus_calledMultipleTimes_AccumulatesSteps() {
        Position testee = new Position(0, 0);
        final var expected = new Position(2, 0);

        final var actual = testee.plus(new Step(1, 0)).plus(new Step(1, 0));

        assertEquals(expected, actual);
    }

    @Test
    public void plus_anyStep_DoesNotChangeOriginalPosition() {
        Position testee = new Position(2, 3);

        testee.plus(new Step(1, 1));

        assertEquals(new Position(2, 3), testee);
    }
}

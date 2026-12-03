package kata;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DirectionTest {

    @ParameterizedTest
    @CsvSource({
            "North, East",
            "East, South",
            "South, West",
            "West, North"
    })
    void right_returnsNextDirectionClockwise(Direction start, Direction expected) {
        assertEquals(expected, start.right());
    }

    @ParameterizedTest
    @CsvSource({
            "North, West",
            "West, South",
            "South, East",
            "East, North"
    })
    void left_returnsNextDirectionCounterClockwise(Direction start, Direction expected) {
        assertEquals(expected, start.left());
    }

    @Test
    void step_north_increasesY() {
        assertEquals(new Step(0, 1), Direction.North.step());
    }

    @Test
    void step_east_increasesX() {
        assertEquals(new Step(1, 0), Direction.East.step());
    }
}
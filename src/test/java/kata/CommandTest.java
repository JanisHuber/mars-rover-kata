package kata;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandTest {


    @Test
    void charF_commandOf_returnCommandForward() {
        Command actual = Command.of('f');

        assertEquals(Command.FORWARDS, actual);
    }

    @Test
    void charB_commandOf_returnCommandBackward() {
        Command actual = Command.of('b');

        assertEquals(Command.BACKWARDS, actual);
    }
}
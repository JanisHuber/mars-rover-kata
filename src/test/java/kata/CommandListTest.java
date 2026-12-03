package kata;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CommandListTest {

    @Test
    void forEach_symbols_passesCommandsInOrder() {
        CommandList testee = new CommandList(List.of('f', 'l', 'b', 'r'));
        final List<Command> actual = new ArrayList<>();

        testee.forEach(actual::add);

        assertEquals(List.of(Command.FORWARDS, Command.LEFT, Command.BACKWARDS, Command.RIGHT), actual);
    }

    @Test
    void forEach_noSymbols_passesNothing() {
        CommandList testee = new CommandList(List.of());
        final List<Command> actual = new ArrayList<>();

        testee.forEach(actual::add);

        assertEquals(List.of(), actual);
    }
}

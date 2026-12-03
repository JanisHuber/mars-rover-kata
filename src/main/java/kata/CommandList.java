package kata;

import java.util.List;
import java.util.function.Consumer;

public final class CommandList {

    private final List<Command> commands;

    public CommandList(List<Character> symbols) {
        this.commands = symbols.stream()
                .map(Command::of)
                .toList();
    }

    public void forEach(Consumer<Command> action) {
        commands.forEach(action);
    }
}

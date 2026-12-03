package kata;

import java.util.ArrayList;
import java.util.List;

public record CommandList(List<Command> commands) {

    public static CommandList of(List<Character> input) {
        List<Command> resultList = new ArrayList<>();

        input.stream().forEach(character -> {
            resultList.add(Command.of(character));
        });

        return new CommandList(resultList);
    }
}

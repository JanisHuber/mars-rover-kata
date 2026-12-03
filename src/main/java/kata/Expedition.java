package kata;

import java.util.List;

public class Expedition {

    private final Rover rover;

    public Expedition(Direction direction) {
        this.rover = new Rover(direction, 5);
    }

    public Location sendExpedition(List<Character> commands) {
        rover.drive(CommandList.of(commands));

        return rover.location();
    }
}

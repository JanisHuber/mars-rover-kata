package kata;

import java.util.List;

public class Expedition {

    private final Rover rover;

    public Expedition(Direction direction) {
        this.rover = new Rover(direction, 5);
    }

    public Location sendExpedition(List<Character> commands) {
        rover.drive(new CommandList(commands));

        return rover.location();
    }
}

package kata;

public class Rover {

    private Location location;
    private final Grid grid;

    public Rover(Direction direction, int size) {
        this.location = new Location(new Position(0, 0), direction);
        this.grid = new Grid(size, size);
    }

    public void drive(CommandList commands) {
        commands.forEach(this::drive);
    }

    public void drive(Command command) {
        updateLocation(command.executeOn(location));
    }
    // tell dont ask
    private void updateLocation(Location location) {
        this.location = location.wrappedIn(grid);
    }

    public Location location() {
        return this.location;
    }
}

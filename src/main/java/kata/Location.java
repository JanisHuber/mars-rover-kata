package kata;

import java.util.Objects;

public class Location {
    private final Position position;
    private final Direction direction;

    public Location(Position position, Direction direction) {
        this.position = position;
        this.direction = direction;
    }

    public Location forwards() {
        return new Location(direction.calculateStep(position), direction);
    }

    public Location backwards() {
        return new Location(oppositeDirection().calculateStep(position), direction);
    }

    public Location wrappedIn(Grid grid) {
        return new Location(grid.wrap(position), direction);
    }

    public Location turnLeft() {
        return new Location(position, direction.left());
    }

    public Location turnRight() {
        return new Location(position, direction.right());
    }

    private Direction oppositeDirection() {
        return direction.left().left();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Location other)) {
            return false;
        }
        return position.equals(other.position) && direction == other.direction;
    }

    @Override
    public int hashCode() {
        return Objects.hash(position, direction);
    }

    @Override
    public String toString() {
        return "Location[" + position + ", " + direction + "]";
    }
}

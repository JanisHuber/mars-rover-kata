package kata;

public enum Direction {
    North(new Step(0, 1)),
    East(new Step(1, 0)),
    South(new Step(0, -1)),
    West(new Step(-1, 0));

    private final static int UPPER_BOUND_OF_DIRECTIONS = 3;
    private final static int LOWER_BOUND_OF_DIRECTIONS = 0;
    private final static int CLOCKWISE_MOVEMENT_INT = 1;
    private final static int COUNTER_CLOCKWISE_MOVEMENT_INT = -1;

    private final Step step;

    Direction(Step step) {
        this.step = step;
    }

    public Step step() {
        return step;
    }

    public Step reverseStep() {
        return step.reverse();
    }

    private static final Direction[] CLOCKWISE = values();

    public Direction right() {
        if (ordinal() == UPPER_BOUND_OF_DIRECTIONS) {
            return North;
        }
        return CLOCKWISE[(ordinal() + CLOCKWISE_MOVEMENT_INT)];
    }

    public Direction left() {
        if (ordinal() == LOWER_BOUND_OF_DIRECTIONS) {
            return West;
        }
        return CLOCKWISE[(ordinal() + COUNTER_CLOCKWISE_MOVEMENT_INT)];
    }
}

package kata;

public class Grid {
    private final int width;
    private final int height;

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public Position wrap(Position position) {
        return new Position(wrapAxis(position.x(), width), wrapAxis(position.y(), height));
    }

    private int wrapAxis(int value, int maxDistance) {
        int fieldCount = 2 * maxDistance + 1;
        return Math.floorMod(value + maxDistance, fieldCount) - maxDistance;
    }
}

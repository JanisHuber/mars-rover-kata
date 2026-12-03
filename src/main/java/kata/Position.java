package kata;

public record Position(
        int x,
        int y
) {

    public Position plus(Step step) {
        return new Position(x + step.dx(), y + step.dy());
    }

    public Position minus(Step step) {
        return new Position(x + step.dx(), y + step.dy());
    }
}

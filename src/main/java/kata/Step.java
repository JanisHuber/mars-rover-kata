package kata;

public record Step(int dx, int dy) {
    public Step reverse() {
        return new Step(this.dx() * -1,this.dy() * -1);
    }
}

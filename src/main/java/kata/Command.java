package kata;

import java.util.Arrays;

//statt primitve char entsprechende Klasse
public enum Command {
    FORWARDS('f') {
        @Override
        public Location executeOn(Location location) {
            return location.forwards();
        }
    },
    BACKWARDS('b') {
        @Override
        public Location executeOn(Location location) {
            return location.backwards();
        }
    },
    LEFT('l') {
        @Override
        public Location executeOn(Location location) {
            return location.turnLeft();
        }
    },
    RIGHT('r') {
        @Override
        public Location executeOn(Location location) {
            return location.turnRight();
        }
    };

    private static final Command[] TBD = values();

    private final Character symbol;

    public static Command of(char commandAsChar) {
        return Arrays.stream(TBD).filter(command -> command.symbol == commandAsChar)
                .findFirst()
                .orElseThrow();
    }

    Command(char symbol) {
        this.symbol = symbol;
    }
    // AUch hier tell dont ask
    public abstract Location executeOn(Location location);
}

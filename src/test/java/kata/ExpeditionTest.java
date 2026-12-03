package kata;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ExpeditionTest {

    @Test
    public void roverFacingNorth_moveForward_roverIncreasedYPosition() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('f');

        Location actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, 1), Direction.North), actual);
    }

    @Test
    public void roverFacingNorth_movebackwards_roverDecreasedYPosition() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('b');

        Location actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, -1), Direction.North), actual);
    }

    @Test
    public void roverFacingSouth_moveForwards_roverDecreasedYPosition() {
        final Direction direction = Direction.South;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('f');

        Location actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, -1), Direction.South), actual);
    }

    @Test
    public void roverFacingSouth_moveBackwards_roverIncreasedYPosition() {
        final Direction direction = Direction.South;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('b');

        Location actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, 1), Direction.South), actual);
    }

    @Test
    public void roverFacingNorth_turnLeftMoveForwards_roverMovedLeft() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('l', 'f');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(-1, 0), Direction.West), actual);
    }

    @Test
    public void roverFacingNorth_turnRightMoveForwards_roverMovedRight() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('r', 'f');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(1, 0), Direction.East), actual);
    }

    @Test
    public void roverFacingEast_turnRightMoveForwards_roverMovedSouth() {
        final Direction direction = Direction.East;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('r', 'f');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, -1), Direction.South), actual);
    }

    @Test
    public void noCommands_roverStaysAtStartPosition() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of();

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, 0), Direction.North), actual);
    }

    @Test
    public void roverFacingNorth_onlyTurns_roverStaysAtStartPosition() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('l', 'r', 'r', 'l');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, 0), Direction.North), actual);
    }

    @Test
    public void roverFacingNorth_turnRightFourTimesMoveForwards_roverStillFacesNorth() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('r', 'r', 'r', 'r', 'f');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, 1), Direction.North), actual);
    }

    @Test
    public void roverFacingNorth_driveSquare_roverBackAtStartPosition() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('f', 'r', 'f', 'r', 'f', 'r', 'f');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, 0), Direction.West), actual);
    }

    @Test
    public void roverFacingNorth_mixedCommands_roverAtExpectedPosition() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('f', 'f', 'r', 'f', 'f', 'f', 'l', 'b');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(3, 1), Direction.North), actual);
    }

    @Test
    public void roverFacingNorth_driveBeyondNorthEdge_roverAppearsAtSouthEdge() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('f', 'f', 'f', 'f', 'f', 'f');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, -5), Direction.North), actual);
    }

    @Test
    public void roverFacingNorth_driveBackwardsBeyondSouthEdge_roverAppearsAtNorthEdge() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('b', 'b', 'b', 'b', 'b', 'b');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, 5), Direction.North), actual);
    }

    @Test
    public void roverFacingEast_driveBeyondEastEdge_roverAppearsAtWestEdge() {
        final Direction direction = Direction.East;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('f', 'f', 'f', 'f', 'f', 'f');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(-5, 0), Direction.East), actual);
    }

    @Test
    public void roverFacingWest_driveBeyondWestEdge_roverAppearsAtEastEdge() {
        final Direction direction = Direction.West;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('f', 'f', 'f', 'f', 'f', 'f');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(5, 0), Direction.West), actual);
    }

    @Test
    public void roverFacingNorth_driveOnceAroundPlanet_roverBackAtStartPosition() {
        final Direction direction = Direction.North;
        Expedition testeee = new Expedition(direction);
        final List<Character> commands = List.of('f', 'f', 'f', 'f', 'f', 'f', 'f', 'f', 'f', 'f', 'f');

        final var actual = testeee.sendExpedition(commands);

        assertEquals(new Location(new Position(0, 0), Direction.North), actual);
    }
}
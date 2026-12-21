import java.util.Arrays;
import java.util.EnumSet;
import java.util.Set;

public enum Tile {

    OBSTRUCTION('#', 0),
    VERTICAL('|', 2, Direction.UP, Direction.DOWN),
    HORIZONTAL('-', 3, Direction.LEFT, Direction.RIGHT),
    DOWN_RIGHT('F', 5, Direction.DOWN, Direction.RIGHT),
    DOWN_LEFT('7', 7, Direction.DOWN, Direction.LEFT),
    UP_RIGHT('L', 11, Direction.UP, Direction.RIGHT),
    UP_LEFT('J', 13, Direction.UP, Direction.LEFT);

    private final char symbol;
    private final int printTime;
    private final Set<Direction> connections = EnumSet.noneOf(Direction.class);

    Tile(char symbol, int printTime, Direction... connections) {
        this.symbol = symbol;
        this.printTime = printTime;
        this.connections.addAll(Arrays.asList(connections));
    }

    public static Tile fromSymbol(char symbol) {
        return Arrays.stream(values())
                .filter(tile -> tile.symbol == symbol)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown tile: " + symbol));
    }

    public static Tile withConnections(Set<Direction> connections) {
        return Arrays.stream(values())
                .filter(tile -> tile.connections.equals(connections))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No tile connects " + connections));
    }

    public static Set<Tile> traces() {
        return EnumSet.complementOf(EnumSet.of(OBSTRUCTION));
    }

    public boolean connects(Direction direction) {
        return connections.contains(direction);
    }

    public boolean isTrace() {
        return this != OBSTRUCTION;
    }

    public int printTime() {
        return printTime;
    }
}

import java.util.Arrays;
import java.util.List;

public record Position(int row, int column) {

    public Position moved(Move move) {
        return new Position(row + move.rowStep(), column + move.columnStep());
    }

    public List<Position> neighbours() {
        return Arrays.stream(Move.values())
                .map(this::moved)
                .toList();
    }
}

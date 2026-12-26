import java.util.Arrays;
import java.util.List;

public record Position(int row, int column) {

    public List<Position> neighbours() {
        return Arrays.stream(Side.values())
                .map(side -> new Position(row + side.rowStep(), column + side.columnStep()))
                .toList();
    }
}

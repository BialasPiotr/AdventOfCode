import java.util.List;
import java.util.Set;

public class BoardParser {

    private static final char DAMAGED = '.';

    public Board parse(List<String> lines) {
        Board board = new Board();
        for (int row = 0; row < lines.size(); row++) {
            String line = lines.get(row);
            for (int column = 0; column < line.length(); column++) {
                board.place(new Position(row, column), tilesFor(line.charAt(column)));
            }
        }
        return board;
    }

    private Set<Tile> tilesFor(char symbol) {
        return symbol == DAMAGED ? Tile.traces() : Set.of(Tile.fromSymbol(symbol));
    }
}

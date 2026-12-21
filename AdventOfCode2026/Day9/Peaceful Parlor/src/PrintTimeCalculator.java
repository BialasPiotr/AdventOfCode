public class PrintTimeCalculator {

    private static final long ROW_FACTOR = 1;
    private static final long COLUMN_FACTOR = 1000;

    public long totalPrintTime(Board board) {
        return board.positions().stream()
                .mapToLong(position -> board.tileAt(position)
                        .filter(Tile::isTrace)
                        .map(tile -> tile.printTime() * positionFactor(position))
                        .orElse(0L))
                .sum();
    }

    private long positionFactor(Position position) {
        return 1 + ROW_FACTOR * position.row() + COLUMN_FACTOR * position.column();
    }
}

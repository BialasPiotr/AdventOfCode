public record Position(int row, int column) {

    public Position neighbour(Direction direction) {
        return new Position(row + direction.rowStep(), column + direction.columnStep());
    }
}

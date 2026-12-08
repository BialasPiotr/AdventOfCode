public record Position(int row, int column) {

    public Position plus(Position other) {
        return new Position(row + other.row, column + other.column);
    }

    public Position minus(Position other) {
        return new Position(row - other.row, column - other.column);
    }

    public Position rotateClockwise() {
        return new Position(column, -row);
    }
}
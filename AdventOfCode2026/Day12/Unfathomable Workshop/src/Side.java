public enum Side {

    LEFT(0, -1),
    RIGHT(0, 1),
    TOP(-1, 0),
    BOTTOM(1, 0);

    private final int rowStep;
    private final int columnStep;

    Side(int rowStep, int columnStep) {
        this.rowStep = rowStep;
        this.columnStep = columnStep;
    }

    public int rowStep() {
        return rowStep;
    }

    public int columnStep() {
        return columnStep;
    }

    public Side opposite() {
        return switch (this) {
            case LEFT -> RIGHT;
            case RIGHT -> LEFT;
            case TOP -> BOTTOM;
            case BOTTOM -> TOP;
        };
    }

    public Position doorIn(int size) {
        int middle = size / 2;
        return switch (this) {
            case LEFT -> new Position(middle, 0);
            case RIGHT -> new Position(middle, size - 1);
            case TOP -> new Position(0, middle);
            case BOTTOM -> new Position(size - 1, middle);
        };
    }
}

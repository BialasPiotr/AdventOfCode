public record Link(Position first, Position second) {

    public static Link between(Position one, Position other) {
        return isBefore(one, other) ? new Link(one, other) : new Link(other, one);
    }

    private static boolean isBefore(Position one, Position other) {
        return one.row() < other.row() || (one.row() == other.row() && one.column() < other.column());
    }
}

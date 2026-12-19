public record Point(int x, int y) {

    public Point plus(Point other) {
        return new Point(x + other.x, y + other.y);
    }

    public Point midpoint(Point other) {
        return new Point((x + other.x) / 2, (y + other.y) / 2);
    }
}
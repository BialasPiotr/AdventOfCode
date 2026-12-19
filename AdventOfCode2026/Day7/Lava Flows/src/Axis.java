import java.util.function.ToIntFunction;

public enum Axis {

    HORIZONTAL(Point::x),
    VERTICAL(Point::y);

    private final ToIntFunction<Point> coordinate;

    Axis(ToIntFunction<Point> coordinate) {
        this.coordinate = coordinate;
    }

    public long of(Point point) {
        return coordinate.applyAsInt(point);
    }
}
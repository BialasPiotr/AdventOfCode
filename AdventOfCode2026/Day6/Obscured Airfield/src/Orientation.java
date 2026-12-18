import java.util.function.UnaryOperator;

public enum Orientation {

    IDENTITY(point -> new Point(point.x(), point.y())),
    ROTATE_90(point -> new Point(-point.y(), point.x())),
    ROTATE_180(point -> new Point(-point.x(), -point.y())),
    ROTATE_270(point -> new Point(point.y(), -point.x())),
    FLIP_HORIZONTAL(point -> new Point(-point.x(), point.y())),
    FLIP_VERTICAL(point -> new Point(point.x(), -point.y())),
    FLIP_DIAGONAL(point -> new Point(point.y(), point.x())),
    FLIP_ANTI_DIAGONAL(point -> new Point(-point.y(), -point.x()));

    private final UnaryOperator<Point> transformation;

    Orientation(UnaryOperator<Point> transformation) {
        this.transformation = transformation;
    }

    public Point apply(Point point) {
        return transformation.apply(point);
    }
}
import java.util.Map;

public class GridLayout {

    private final Map<Integer, Point> positions;
    private final int side;

    public GridLayout(Map<Integer, Point> positions, int side) {
        this.positions = Map.copyOf(positions);
        this.side = side;
    }

    public Point positionOf(int light) {
        Point position = positions.get(light);
        if (position == null) {
            throw new IllegalArgumentException("Unknown light: " + light);
        }
        return position;
    }

    public int lightAt(Point point) {
        return positions.entrySet().stream()
                .filter(entry -> entry.getValue().equals(point))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No light at " + point));
    }

    public Point center() {
        return new Point(side / 2, side / 2);
    }
}
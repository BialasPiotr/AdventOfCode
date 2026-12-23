import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Region {

    private static final char CRYSTAL = '#';
    private static final char ROBOT = '@';
    private static final char SHELTER = 'S';

    private final List<String> rows;

    public Region(List<String> rows) {
        this.rows = List.copyOf(rows);
    }

    public List<Position> robots() {
        return positionsOf(ROBOT);
    }

    public List<Position> shelters() {
        return positionsOf(SHELTER);
    }

    public boolean isShelter(Position position) {
        return isInside(position) && symbolAt(position) == SHELTER;
    }

    public boolean isWalkable(Position position) {
        return isInside(position) && symbolAt(position) != CRYSTAL;
    }

    public Map<Position, Integer> distancesFrom(Position start) {
        Map<Position, Integer> distances = new HashMap<>(Map.of(start, 0));
        Queue<Position> queue = new ArrayDeque<>(List.of(start));

        while (!queue.isEmpty()) {
            Position current = queue.poll();
            for (Position next : current.neighbours()) {
                if (isWalkable(next) && !distances.containsKey(next)) {
                    distances.put(next, distances.get(current) + 1);
                    queue.add(next);
                }
            }
        }

        return distances;
    }

    private List<Position> positionsOf(char symbol) {
        List<Position> positions = new ArrayList<>();
        for (int row = 0; row < rows.size(); row++) {
            for (int column = 0; column < rows.get(row).length(); column++) {
                if (rows.get(row).charAt(column) == symbol) {
                    positions.add(new Position(row, column));
                }
            }
        }
        return positions;
    }

    private boolean isInside(Position position) {
        return position.row() >= 0
                && position.row() < rows.size()
                && position.column() >= 0
                && position.column() < rows.get(position.row()).length();
    }

    private char symbolAt(Position position) {
        return rows.get(position.row()).charAt(position.column());
    }
}

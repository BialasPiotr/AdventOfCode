import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class MundaneRoomAnalyzer {

    private static final char WALL = '#';

    public RoomSummary summarize(List<String> layout) {
        int size = layout.size();
        Side[] sides = Side.values();
        long[][] doorDistances = new long[sides.length][sides.length];
        long[] toRightEdge = new long[sides.length];

        for (Side from : sides) {
            Map<Position, Integer> reached = distancesFrom(layout, from.doorIn(size));
            for (Side to : sides) {
                Integer distance = reached.get(to.doorIn(size));
                doorDistances[from.ordinal()][to.ordinal()] = distance == null ? RoomSummary.UNREACHABLE : distance;
            }
            toRightEdge[from.ordinal()] = doorDistances[from.ordinal()][Side.RIGHT.ordinal()];
        }

        long[] fromLeftEdge = doorDistances[Side.LEFT.ordinal()].clone();
        long crossing = doorDistances[Side.LEFT.ordinal()][Side.RIGHT.ordinal()];
        return new RoomSummary(doorDistances, fromLeftEdge, toRightEdge, crossing);
    }

    private Map<Position, Integer> distancesFrom(List<String> layout, Position start) {
        Map<Position, Integer> distances = new HashMap<>(Map.of(start, 0));
        Queue<Position> queue = new ArrayDeque<>(List.of(start));

        while (!queue.isEmpty()) {
            Position current = queue.poll();
            for (Position next : current.neighbours()) {
                if (isOpen(layout, next) && !distances.containsKey(next)) {
                    distances.put(next, distances.get(current) + 1);
                    queue.add(next);
                }
            }
        }

        return distances;
    }

    private boolean isOpen(List<String> layout, Position position) {
        return position.row() >= 0
                && position.row() < layout.size()
                && position.column() >= 0
                && position.column() < layout.get(position.row()).length()
                && layout.get(position.row()).charAt(position.column()) != WALL;
    }
}

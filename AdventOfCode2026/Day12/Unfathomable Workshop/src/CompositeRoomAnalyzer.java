import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

public class CompositeRoomAnalyzer {

    public RoomSummary summarize(RoomSummary[][] children) {
        DoorGraph graph = new DoorGraph(children);
        Map<Side, Integer> outerDoors = outerDoors(graph, children.length);
        Side[] sides = Side.values();

        long[][] doorDistances = new long[sides.length][sides.length];
        long[] toRightEdge = new long[sides.length];
        for (Side from : sides) {
            long[] distances = graph.shortestDistances(Map.of(outerDoors.get(from), 0L));
            for (Side to : sides) {
                doorDistances[from.ordinal()][to.ordinal()] = distances[outerDoors.get(to)];
            }
            toRightEdge[from.ordinal()] = distanceToRightEdge(graph, children, distances);
        }

        long[] fromLeft = graph.shortestDistances(leftEdgeSources(graph, children));
        long[] fromLeftEdge = new long[sides.length];
        for (Side to : sides) {
            fromLeftEdge[to.ordinal()] = fromLeft[outerDoors.get(to)];
        }

        return new RoomSummary(doorDistances, fromLeftEdge, toRightEdge, distanceToRightEdge(graph, children, fromLeft));
    }

    private Map<Side, Integer> outerDoors(DoorGraph graph, int size) {
        int middle = size / 2;
        Map<Side, Integer> doors = new EnumMap<>(Side.class);
        doors.put(Side.LEFT, graph.node(middle, 0, Side.LEFT));
        doors.put(Side.RIGHT, graph.node(middle, size - 1, Side.RIGHT));
        doors.put(Side.TOP, graph.node(0, middle, Side.TOP));
        doors.put(Side.BOTTOM, graph.node(size - 1, middle, Side.BOTTOM));
        return doors;
    }

    private Map<Integer, Long> leftEdgeSources(DoorGraph graph, RoomSummary[][] children) {
        Map<Integer, Long> sources = new HashMap<>();
        for (int row = 0; row < children.length; row++) {
            for (Side door : Side.values()) {
                long distance = children[row][0].fromLeftEdge(door);
                if (distance < RoomSummary.UNREACHABLE) {
                    sources.merge(graph.node(row, 0, door), distance, Math::min);
                }
            }
        }
        return sources;
    }

    private long distanceToRightEdge(DoorGraph graph, RoomSummary[][] children, long[] distances) {
        int last = children.length - 1;
        long best = RoomSummary.UNREACHABLE;
        for (int row = 0; row < children.length; row++) {
            for (Side door : Side.values()) {
                long toDoor = distances[graph.node(row, last, door)];
                long exit = children[row][last].toRightEdge(door);
                if (toDoor < RoomSummary.UNREACHABLE && exit < RoomSummary.UNREACHABLE) {
                    best = Math.min(best, toDoor + exit);
                }
            }
        }
        return best;
    }
}

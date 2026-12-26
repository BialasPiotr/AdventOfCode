import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.PriorityQueue;

public class DoorGraph {

    private record QueueEntry(long distance, int node) {
    }

    private static final int DOORS_PER_ROOM = Side.values().length;

    private final RoomSummary[][] rooms;
    private final int size;

    public DoorGraph(RoomSummary[][] rooms) {
        this.rooms = rooms;
        this.size = rooms.length;
    }

    public int node(int row, int column, Side side) {
        return (row * size + column) * DOORS_PER_ROOM + side.ordinal();
    }

    public long[] shortestDistances(Map<Integer, Long> sources) {
        long[] distances = new long[size * size * DOORS_PER_ROOM];
        Arrays.fill(distances, RoomSummary.UNREACHABLE);
        PriorityQueue<QueueEntry> queue = new PriorityQueue<>(Comparator.comparingLong(QueueEntry::distance));

        sources.forEach((node, distance) -> {
            if (distance < distances[node]) {
                distances[node] = distance;
                queue.add(new QueueEntry(distance, node));
            }
        });

        while (!queue.isEmpty()) {
            QueueEntry entry = queue.poll();
            if (entry.distance() > distances[entry.node()]) {
                continue;
            }

            int room = entry.node() / DOORS_PER_ROOM;
            int row = room / size;
            int column = room % size;
            Side side = Side.values()[entry.node() % DOORS_PER_ROOM];

            for (Side other : Side.values()) {
                long inside = rooms[row][column].distance(side, other);
                if (other != side && inside < RoomSummary.UNREACHABLE) {
                    relax(distances, queue, node(row, column, other), entry.distance() + inside);
                }
            }

            int nextRow = row + side.rowStep();
            int nextColumn = column + side.columnStep();
            if (nextRow >= 0 && nextRow < size && nextColumn >= 0 && nextColumn < size) {
                relax(distances, queue, node(nextRow, nextColumn, side.opposite()), entry.distance() + 1);
            }
        }

        return distances;
    }

    private void relax(long[] distances, PriorityQueue<QueueEntry> queue, int node, long distance) {
        if (distance < distances[node]) {
            distances[node] = distance;
            queue.add(new QueueEntry(distance, node));
        }
    }
}

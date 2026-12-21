import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

public class TraceDeducer {

    public void deduce(Board board) {
        Queue<Position> pending = new ArrayDeque<>(board.positions());
        Set<Position> queued = new HashSet<>(pending);

        while (!pending.isEmpty()) {
            Position position = pending.poll();
            queued.remove(position);

            if (narrow(board, position)) {
                for (Direction direction : Direction.values()) {
                    Position neighbour = position.neighbour(direction);
                    if (board.contains(neighbour) && queued.add(neighbour)) {
                        pending.add(neighbour);
                    }
                }
            }
        }
    }

    private boolean narrow(Board board, Position position) {
        boolean changed = false;
        for (Direction direction : Direction.values()) {
            Set<Boolean> allowed = board.possibleConnections(position.neighbour(direction), direction.opposite());
            changed |= board.removeCandidates(position, tile -> !allowed.contains(tile.connects(direction)));
        }
        return changed;
    }
}

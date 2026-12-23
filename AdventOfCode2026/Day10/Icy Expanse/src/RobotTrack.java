import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class RobotTrack {

    private final List<Position> cells;
    private final int start;
    private final List<Integer> shelters = new ArrayList<>();
    private final int[][] next;
    private final List<List<List<Integer>>> previous = new ArrayList<>();

    public RobotTrack(Region region, Position robot) {
        this.cells = List.copyOf(region.distancesFrom(robot).keySet());
        Map<Position, Integer> index = new HashMap<>();
        for (int cell = 0; cell < cells.size(); cell++) {
            index.put(cells.get(cell), cell);
            if (region.isShelter(cells.get(cell))) {
                shelters.add(cell);
            }
        }
        this.start = index.get(robot);

        Move[] moves = Move.values();
        this.next = new int[moves.length][cells.size()];
        for (Move move : moves) {
            List<List<Integer>> previousForMove = new ArrayList<>();
            cells.forEach(cell -> previousForMove.add(new ArrayList<>()));
            for (int cell = 0; cell < cells.size(); cell++) {
                Position target = cells.get(cell).moved(move);
                int result = region.isWalkable(target) ? index.get(target) : cell;
                next[move.ordinal()][cell] = result;
                previousForMove.get(result).add(cell);
            }
            previous.add(previousForMove);
        }
    }

    public int start() {
        return start;
    }

    public int size() {
        return cells.size();
    }

    public List<Integer> shelters() {
        return List.copyOf(shelters);
    }

    public boolean isShelter(int cell) {
        return shelters.contains(cell);
    }

    public Set<Position> area() {
        return Set.copyOf(cells);
    }

    public int next(int cell, Move move) {
        return next[move.ordinal()][cell];
    }

    public List<Integer> previous(int cell, Move move) {
        return previous.get(move.ordinal()).get(cell);
    }
}

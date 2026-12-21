import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;

public class Board {

    private final Map<Position, Set<Tile>> candidates = new HashMap<>();

    public void place(Position position, Set<Tile> tiles) {
        candidates.put(position, EnumSet.copyOf(tiles));
    }

    public Set<Position> positions() {
        return Set.copyOf(candidates.keySet());
    }

    public boolean contains(Position position) {
        return candidates.containsKey(position);
    }

    public Optional<Tile> tileAt(Position position) {
        Set<Tile> tiles = candidates.get(position);
        return tiles != null && tiles.size() == 1 ? Optional.of(tiles.iterator().next()) : Optional.empty();
    }

    public Set<Boolean> possibleConnections(Position position, Direction direction) {
        Set<Tile> tiles = candidates.get(position);
        if (tiles == null) {
            return Set.of(false);
        }

        Set<Boolean> possible = new HashSet<>();
        for (Tile tile : tiles) {
            possible.add(tile.connects(direction));
        }
        return possible;
    }

    public boolean removeCandidates(Position position, Predicate<Tile> condition) {
        Set<Tile> tiles = candidates.get(position);
        boolean changed = tiles.removeIf(condition);
        if (tiles.isEmpty()) {
            throw new IllegalStateException("No tile fits at " + position);
        }
        return changed;
    }
}

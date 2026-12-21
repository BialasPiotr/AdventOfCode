import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class Circuit {

    private static final int LINKS_PER_TRACE = 2;

    private final Set<Position> cells;
    private final Map<Link, LinkState> links = new HashMap<>();
    private final Map<Position, List<Link>> linksByCell = new HashMap<>();
    private final Map<Position, Position> otherEnd = new HashMap<>();
    private final Map<Position, Integer> fragmentSize = new HashMap<>();
    private final Queue<Position> pending = new ArrayDeque<>();

    public Circuit(Set<Position> cells) {
        this.cells = Set.copyOf(cells);
        for (Position cell : this.cells) {
            otherEnd.put(cell, cell);
            fragmentSize.put(cell, 1);
            linksByCell.put(cell, new ArrayList<>());
        }
        for (Position cell : this.cells) {
            for (Direction direction : List.of(Direction.RIGHT, Direction.DOWN)) {
                Position neighbour = cell.neighbour(direction);
                if (this.cells.contains(neighbour)) {
                    Link link = Link.between(cell, neighbour);
                    links.put(link, LinkState.UNKNOWN);
                    linksByCell.get(cell).add(link);
                    linksByCell.get(neighbour).add(link);
                }
            }
        }
    }

    public void fixTile(Position cell, Tile tile) {
        for (Direction direction : Direction.values()) {
            Position neighbour = cell.neighbour(direction);
            boolean neighbourIsTrace = cells.contains(neighbour);
            if (tile.connects(direction)) {
                if (!neighbourIsTrace) {
                    throw new IllegalStateException("Trace at " + cell + " leads nowhere");
                }
                set(Link.between(cell, neighbour), LinkState.CONNECTED);
            } else if (neighbourIsTrace) {
                set(Link.between(cell, neighbour), LinkState.CUT);
            }
        }
    }

    public void propagate() {
        pending.addAll(cells);
        while (!pending.isEmpty()) {
            Position cell = pending.poll();
            List<Link> connected = linksIn(cell, LinkState.CONNECTED);
            List<Link> unknown = linksIn(cell, LinkState.UNKNOWN);

            if (connected.size() > LINKS_PER_TRACE || connected.size() + unknown.size() < LINKS_PER_TRACE) {
                throw new IllegalStateException("No valid trace fits at " + cell);
            }
            if (connected.size() == LINKS_PER_TRACE) {
                unknown.forEach(link -> set(link, LinkState.CUT));
            } else if (connected.size() + unknown.size() == LINKS_PER_TRACE) {
                unknown.forEach(link -> set(link, LinkState.CONNECTED));
            }
        }
    }

    public boolean isComplete() {
        return !links.containsValue(LinkState.UNKNOWN);
    }

    public Set<Direction> connectionsAt(Position cell) {
        Set<Direction> connections = EnumSet.noneOf(Direction.class);
        for (Direction direction : Direction.values()) {
            if (links.get(Link.between(cell, cell.neighbour(direction))) == LinkState.CONNECTED) {
                connections.add(direction);
            }
        }
        return connections;
    }

    private List<Link> linksIn(Position cell, LinkState state) {
        return linksByCell.get(cell).stream()
                .filter(link -> links.get(link) == state)
                .toList();
    }

    private void set(Link link, LinkState state) {
        LinkState current = links.get(link);
        if (current == state) {
            return;
        }
        if (current != LinkState.UNKNOWN) {
            throw new IllegalStateException("Contradiction at " + link);
        }

        links.put(link, state);
        pending.add(link.first());
        pending.add(link.second());

        if (state == LinkState.CONNECTED) {
            joinFragments(link);
        }
    }

    private void joinFragments(Link link) {
        Position firstEnd = otherEnd.get(link.first());
        Position secondEnd = otherEnd.get(link.second());

        if (firstEnd.equals(link.second())) {
            if (fragmentSize.get(link.first()) != cells.size()) {
                throw new IllegalStateException("Loop closed before reaching every trace");
            }
            return;
        }

        int size = fragmentSize.get(firstEnd) + fragmentSize.get(secondEnd);
        otherEnd.put(firstEnd, secondEnd);
        otherEnd.put(secondEnd, firstEnd);
        fragmentSize.put(firstEnd, size);
        fragmentSize.put(secondEnd, size);

        if (size < cells.size()) {
            Link shortcut = Link.between(firstEnd, secondEnd);
            if (links.get(shortcut) == LinkState.UNKNOWN) {
                set(shortcut, LinkState.CUT);
            }
        }
    }
}

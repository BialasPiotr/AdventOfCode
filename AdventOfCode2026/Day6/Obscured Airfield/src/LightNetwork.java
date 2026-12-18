import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class LightNetwork {

    private static final int CORNER_CONNECTIONS = 2;

    private final Map<Integer, Set<Integer>> connections = new HashMap<>();

    public LightNetwork(List<Wire> wires) {
        for (Wire wire : wires) {
            connections.computeIfAbsent(wire.from(), light -> new HashSet<>()).add(wire.to());
            connections.computeIfAbsent(wire.to(), light -> new HashSet<>()).add(wire.from());
        }
    }

    public Set<Integer> lights() {
        return Set.copyOf(connections.keySet());
    }

    public List<Integer> corners() {
        return connections.entrySet().stream()
                .filter(entry -> entry.getValue().size() == CORNER_CONNECTIONS)
                .map(Map.Entry::getKey)
                .toList();
    }

    public Map<Integer, Integer> distancesFrom(int start) {
        Map<Integer, Integer> distances = new HashMap<>(Map.of(start, 0));
        Queue<Integer> queue = new ArrayDeque<>(List.of(start));

        while (!queue.isEmpty()) {
            int light = queue.poll();
            for (int neighbour : connections.get(light)) {
                if (!distances.containsKey(neighbour)) {
                    distances.put(neighbour, distances.get(light) + 1);
                    queue.add(neighbour);
                }
            }
        }

        return distances;
    }
}
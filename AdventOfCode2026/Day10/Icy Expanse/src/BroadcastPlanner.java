import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.stream.IntStream;

public class BroadcastPlanner {

    public int minimumInstructions(Region region) {
        List<RobotTrack> tracks = region.robots().stream()
                .map(robot -> new RobotTrack(region, robot))
                .toList();
        ensureSeparated(tracks);

        PairwiseHeuristic heuristic = new PairwiseHeuristic(tracks);
        List<Integer> start = tracks.stream().map(RobotTrack::start).toList();

        Map<List<Integer>, Integer> bestCost = new HashMap<>(Map.of(start, 0));
        PriorityQueue<SearchNode> open = new PriorityQueue<>(Comparator.comparingInt(SearchNode::estimate));
        open.add(new SearchNode(start, 0, heuristic.estimate(start)));

        while (!open.isEmpty()) {
            SearchNode node = open.poll();
            if (node.cost() > bestCost.get(node.state())) {
                continue;
            }
            if (allSheltered(tracks, node.state())) {
                return node.cost();
            }

            for (Move move : Move.values()) {
                List<Integer> next = broadcast(tracks, node.state(), move);
                int nextCost = node.cost() + 1;
                int remaining = heuristic.estimate(next);
                if (remaining != PairDistances.UNREACHABLE && nextCost < bestCost.getOrDefault(next, Integer.MAX_VALUE)) {
                    bestCost.put(next, nextCost);
                    open.add(new SearchNode(next, nextCost, nextCost + remaining));
                }
            }
        }

        throw new IllegalStateException("Robots can never be sheltered at the same time");
    }

    private List<Integer> broadcast(List<RobotTrack> tracks, List<Integer> state, Move move) {
        return IntStream.range(0, tracks.size())
                .mapToObj(robot -> tracks.get(robot).next(state.get(robot), move))
                .toList();
    }

    private boolean allSheltered(List<RobotTrack> tracks, List<Integer> state) {
        return IntStream.range(0, tracks.size())
                .allMatch(robot -> tracks.get(robot).isShelter(state.get(robot)));
    }

    private void ensureSeparated(List<RobotTrack> tracks) {
        Set<Position> seen = new HashSet<>();
        for (RobotTrack track : tracks) {
            for (Position position : track.area()) {
                if (!seen.add(position)) {
                    throw new IllegalStateException("Robots share an area, so they could collide");
                }
            }
        }
    }
}

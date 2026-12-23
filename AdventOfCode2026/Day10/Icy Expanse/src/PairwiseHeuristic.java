import java.util.ArrayList;
import java.util.List;

public class PairwiseHeuristic {

    private record RobotPair(int first, int second, PairDistances distances) {
    }

    private final List<RobotPair> pairs = new ArrayList<>();

    public PairwiseHeuristic(List<RobotTrack> tracks) {
        for (int first = 0; first < tracks.size(); first++) {
            for (int second = first + 1; second < tracks.size(); second++) {
                pairs.add(new RobotPair(first, second, new PairDistances(tracks.get(first), tracks.get(second))));
            }
        }
    }

    public int estimate(List<Integer> state) {
        int estimate = 0;
        for (RobotPair pair : pairs) {
            int distance = pair.distances().toShelters(state.get(pair.first()), state.get(pair.second()));
            if (distance == PairDistances.UNREACHABLE) {
                return PairDistances.UNREACHABLE;
            }
            estimate = Math.max(estimate, distance);
        }
        return estimate;
    }
}

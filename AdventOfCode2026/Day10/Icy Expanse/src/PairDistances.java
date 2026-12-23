import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

public class PairDistances {

    public static final int UNREACHABLE = Integer.MAX_VALUE;

    private final RobotTrack second;
    private final int[] distances;

    public PairDistances(RobotTrack first, RobotTrack second) {
        this.second = second;
        this.distances = new int[first.size() * second.size()];
        Arrays.fill(distances, UNREACHABLE);

        Queue<Integer> queue = new ArrayDeque<>();
        for (int firstShelter : first.shelters()) {
            for (int secondShelter : second.shelters()) {
                int goal = index(firstShelter, secondShelter);
                distances[goal] = 0;
                queue.add(goal);
            }
        }

        while (!queue.isEmpty()) {
            int state = queue.poll();
            int firstCell = state / second.size();
            int secondCell = state % second.size();
            for (Move move : Move.values()) {
                for (int previousFirst : first.previous(firstCell, move)) {
                    for (int previousSecond : second.previous(secondCell, move)) {
                        int previous = index(previousFirst, previousSecond);
                        if (distances[previous] == UNREACHABLE) {
                            distances[previous] = distances[state] + 1;
                            queue.add(previous);
                        }
                    }
                }
            }
        }
    }

    public int toShelters(int firstCell, int secondCell) {
        return distances[index(firstCell, secondCell)];
    }

    private int index(int firstCell, int secondCell) {
        return firstCell * second.size() + secondCell;
    }
}

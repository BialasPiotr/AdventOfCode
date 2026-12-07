import java.util.List;

public class WaypointDistanceSolver implements PuzzleSolver {

    private final WaypointCycle cycle;

    public WaypointDistanceSolver(WaypointCycle cycle) {
        this.cycle = cycle;
    }

    @Override
    public long solve(List<String> lines) {
        String program = String.join("", lines);
        char currentColor = cycle.startColor();
        long totalDistance = 0;

        for (char nextColor : program.toCharArray()) {
            totalDistance += cycle.distance(currentColor, nextColor);
            currentColor = nextColor;
        }

        return totalDistance;
    }
}
import java.util.Comparator;
import java.util.List;

public class FarthestRouteSolver implements PuzzleSolver {

    private final WaypointCycle cycle;

    public FarthestRouteSolver(WaypointCycle cycle) {
        this.cycle = cycle;
    }

    @Override
    public long solve(List<String> lines) {
        InstructionPool pool = new InstructionPool(String.join("", lines));
        char currentColor = cycle.startColor();
        long totalDistance = 0;

        while (!pool.isEmpty()) {
            char nextColor = farthestColor(currentColor, pool);
            totalDistance += cycle.distance(currentColor, nextColor);
            pool.take(nextColor);
            currentColor = nextColor;
        }

        return totalDistance;
    }

    private char farthestColor(char currentColor, InstructionPool pool) {
        return pool.availableColors().stream()
                .max(Comparator.comparingInt(color -> cycle.distance(currentColor, color)))
                .orElseThrow();
    }
}
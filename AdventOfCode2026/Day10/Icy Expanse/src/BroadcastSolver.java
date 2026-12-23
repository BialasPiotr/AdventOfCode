import java.util.List;

public class BroadcastSolver implements PuzzleSolver {

    private final RegionParser parser;
    private final BroadcastPlanner planner;

    public BroadcastSolver(RegionParser parser, BroadcastPlanner planner) {
        this.parser = parser;
        this.planner = planner;
    }

    @Override
    public String solve(List<String> lines) {
        long product = 1;
        for (Region region : parser.parse(lines)) {
            product = Math.multiplyExact(product, planner.minimumInstructions(region));
        }
        return String.valueOf(product);
    }
}

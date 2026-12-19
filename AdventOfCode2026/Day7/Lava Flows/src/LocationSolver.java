import java.util.List;

public class LocationSolver implements PuzzleSolver {

    private final ConstraintParser parser;
    private final String target;

    public LocationSolver(ConstraintParser parser, String target) {
        this.parser = parser;
        this.target = target;
    }

    @Override
    public String solve(List<String> lines) {
        List<LocationConstraint> constraints = parser.parse(lines);
        long x = solveAxis(constraints, Axis.HORIZONTAL);
        long y = solveAxis(constraints, Axis.VERTICAL);
        return x + "," + y;
    }

    private long solveAxis(List<LocationConstraint> constraints, Axis axis) {
        LinearSystem system = new LinearSystem();
        constraints.forEach(constraint -> system.add(constraint.equation(axis)));
        return system.valueOf(target)
                .orElseThrow(() -> new IllegalStateException("Cannot locate " + target))
                .toLongExact();
    }
}
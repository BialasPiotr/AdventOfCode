import java.util.List;

public class ReachableSumSolver implements PuzzleSolver {

    private final ButtonParser parser;
    private final MicrowaveLimits limits;

    public ReachableSumSolver(ButtonParser parser, MicrowaveLimits limits) {
        this.parser = parser;
        this.limits = limits;
    }

    @Override
    public long solve(List<String> lines) {
        Microwave microwave = new Microwave(parser.parseAll(lines), limits);
        return microwave.reachableValues().stream()
                .mapToLong(Long::longValue)
                .sum();
    }
}
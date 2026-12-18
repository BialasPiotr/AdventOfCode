import java.util.List;

public class CenterLightSolver implements PuzzleSolver {

    private final WiringParser parser;
    private final GridReconstructor reconstructor;

    public CenterLightSolver(WiringParser parser, GridReconstructor reconstructor) {
        this.parser = parser;
        this.reconstructor = reconstructor;
    }

    @Override
    public String solve(List<String> lines) {
        GridLayout layout = reconstructor.reconstruct(new LightNetwork(parser.parse(lines)));
        return String.valueOf(layout.lightAt(layout.center()));
    }
}
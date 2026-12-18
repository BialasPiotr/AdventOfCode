import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class OrientedLightSolver implements PuzzleSolver {

    private final WiringParser parser;
    private final GridReconstructor reconstructor;
    private final Map<Integer, Point> anchors;
    private final int targetLight;

    public OrientedLightSolver(WiringParser parser, GridReconstructor reconstructor,
                               Map<Integer, Point> anchors, int targetLight) {
        this.parser = parser;
        this.reconstructor = reconstructor;
        this.anchors = Map.copyOf(anchors);
        this.targetLight = targetLight;
    }

    @Override
    public String solve(List<String> lines) {
        GridLayout layout = reconstructor.reconstruct(new LightNetwork(parser.parse(lines)));
        Map.Entry<Integer, Point> reference = anchors.entrySet().iterator().next();
        Point localReference = layout.positionOf(reference.getKey());

        GridPlacement placement = Arrays.stream(Orientation.values())
                .map(orientation -> new GridPlacement(orientation, localReference, reference.getValue()))
                .filter(candidate -> matchesAllAnchors(candidate, layout))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("No orientation matches the anchors"));

        Point target = placement.place(layout.positionOf(targetLight));
        return target.x() + "," + target.y();
    }

    private boolean matchesAllAnchors(GridPlacement placement, GridLayout layout) {
        return anchors.entrySet().stream()
                .allMatch(anchor -> placement.place(layout.positionOf(anchor.getKey())).equals(anchor.getValue()));
    }
}
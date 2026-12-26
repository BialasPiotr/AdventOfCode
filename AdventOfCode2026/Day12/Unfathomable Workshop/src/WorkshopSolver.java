import java.util.List;

public class WorkshopSolver implements PuzzleSolver {

    private final SchematicParser parser;
    private final MundaneRoomAnalyzer mundaneAnalyzer;
    private final CompositeRoomAnalyzer compositeAnalyzer;
    private final char startRoom;
    private final int expansions;

    public WorkshopSolver(SchematicParser parser, MundaneRoomAnalyzer mundaneAnalyzer,
                          CompositeRoomAnalyzer compositeAnalyzer, char startRoom, int expansions) {
        this.parser = parser;
        this.mundaneAnalyzer = mundaneAnalyzer;
        this.compositeAnalyzer = compositeAnalyzer;
        this.startRoom = startRoom;
        this.expansions = expansions;
    }

    @Override
    public String solve(List<String> lines) {
        WorkshopNavigator navigator = new WorkshopNavigator(parser.parse(lines), mundaneAnalyzer, compositeAnalyzer);
        long steps = navigator.summarize(startRoom, expansions + 1).crossing();
        if (steps >= RoomSummary.UNREACHABLE) {
            throw new IllegalStateException("The receiving department cannot be reached");
        }
        return String.valueOf(steps);
    }
}

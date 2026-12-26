import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WorkshopNavigator {

    private record Level(char room, int depth) {
    }

    private final Schematic schematic;
    private final MundaneRoomAnalyzer mundaneAnalyzer;
    private final CompositeRoomAnalyzer compositeAnalyzer;
    private final Map<Level, RoomSummary> cache = new HashMap<>();

    public WorkshopNavigator(Schematic schematic, MundaneRoomAnalyzer mundaneAnalyzer, CompositeRoomAnalyzer compositeAnalyzer) {
        this.schematic = schematic;
        this.mundaneAnalyzer = mundaneAnalyzer;
        this.compositeAnalyzer = compositeAnalyzer;
    }

    public RoomSummary summarize(char room, int depth) {
        Level level = new Level(room, depth);
        RoomSummary cached = cache.get(level);
        if (cached != null) {
            return cached;
        }

        RoomSummary summary = depth == 0
                ? mundaneAnalyzer.summarize(schematic.room(room).layout())
                : compositeAnalyzer.summarize(children(room, depth));
        cache.put(level, summary);
        return summary;
    }

    private RoomSummary[][] children(char room, int depth) {
        List<String> template = schematic.room(room).template();
        RoomSummary[][] children = new RoomSummary[template.size()][template.size()];
        for (int row = 0; row < template.size(); row++) {
            for (int column = 0; column < template.size(); column++) {
                children[row][column] = summarize(template.get(row).charAt(column), depth - 1);
            }
        }
        return children;
    }
}

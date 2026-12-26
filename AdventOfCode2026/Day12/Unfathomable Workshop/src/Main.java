import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final char START_ROOM = 'T';
    private static final int EXPANSIONS = 8;

    public static void main(String[] args) {
        SchematicParser parser = new SchematicParser();
        MundaneRoomAnalyzer mundaneAnalyzer = new MundaneRoomAnalyzer();
        CompositeRoomAnalyzer compositeAnalyzer = new CompositeRoomAnalyzer();

        Map<Integer, Puzzle> puzzles = Map.of(
                1, new Puzzle(Path.of("Resources", "input1.txt"),
                        new WorkshopSolver(parser, mundaneAnalyzer, compositeAnalyzer, START_ROOM, EXPANSIONS))
        );

        PuzzleRunner runner = new PuzzleRunner(puzzles, new FileInputReader());
        new ConsoleMenu(runner, new Scanner(System.in)).start();
    }
}

import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        RegionParser parser = new RegionParser();
        ShelterAssigner assigner = new ShelterAssigner();
        BroadcastPlanner planner = new BroadcastPlanner();

        Map<Integer, Puzzle> puzzles = Map.of(
                1, new Puzzle(Path.of("Resources", "input1.txt"), new ShelterSolver(parser, assigner)),
                2, new Puzzle(Path.of("Resources", "input2.txt"), new BroadcastSolver(parser, planner))
        );

        PuzzleRunner runner = new PuzzleRunner(puzzles, new FileInputReader());
        new ConsoleMenu(runner, new Scanner(System.in)).start();
    }
}

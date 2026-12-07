import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        WaypointCycle cycle = new WaypointCycle("roygbv");

        Map<Integer, Puzzle> puzzles = Map.of(
                1, new Puzzle(Path.of("Resources", "input1.txt"), new WaypointDistanceSolver(cycle)),
                2, new Puzzle(Path.of("Resources", "input2.txt"), new FarthestRouteSolver(cycle))
        );

        PuzzleRunner runner = new PuzzleRunner(puzzles, new FileInputReader());
        new ConsoleMenu(runner, new Scanner(System.in)).start();
    }
}
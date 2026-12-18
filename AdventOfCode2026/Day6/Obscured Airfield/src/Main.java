import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        WiringParser parser = new WiringParser();
        GridReconstructor reconstructor = new GridReconstructor();
        Map<Integer, Point> anchors = Map.of(
                1, new Point(47, 30),
                2, new Point(29, 59),
                3, new Point(56, 35)
        );

        Map<Integer, Puzzle> puzzles = Map.of(
                1, new Puzzle(Path.of("Resources", "input1.txt"), new CenterLightSolver(parser, reconstructor)),
                2, new Puzzle(Path.of("Resources", "input2.txt"), new OrientedLightSolver(parser, reconstructor, anchors, 2026))
        );

        PuzzleRunner runner = new PuzzleRunner(puzzles, new FileInputReader());
        new ConsoleMenu(runner, new Scanner(System.in)).start();
    }
}
import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Map<Integer, Puzzle> puzzles = Map.of(
                1, new Puzzle(Path.of("Resources", "input1.txt"), new TreeSquareSolver(SquareOrientation.GRID_ALIGNED)),
                2, new Puzzle(Path.of("Resources", "input2.txt"), new TreeSquareSolver(SquareOrientation.ANY_ROTATION))
        );

        PuzzleRunner runner = new PuzzleRunner(puzzles, new FileInputReader());
        new ConsoleMenu(runner, new Scanner(System.in)).start();
    }
}
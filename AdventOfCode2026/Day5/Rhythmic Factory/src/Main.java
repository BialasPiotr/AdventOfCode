import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ButtonParser parser = new ButtonParser();

        Map<Integer, Puzzle> puzzles = Map.of(
                1, new Puzzle(Path.of("Resources", "input1.txt"), new ReachableSumSolver(parser, MicrowaveLimits.ofPresses(3))),
                2, new Puzzle(Path.of("Resources", "input2.txt"), new ReachableSumSolver(parser, MicrowaveLimits.ofDigits(4)))
        );

        PuzzleRunner runner = new PuzzleRunner(puzzles, new FileInputReader());
        new ConsoleMenu(runner, new Scanner(System.in)).start();
    }
}
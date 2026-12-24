import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final long PI_ITEM_NUMBER = 2026;

    public static void main(String[] args) {
        InstructionParser parser = new InstructionParser();

        Map<Integer, Puzzle> puzzles = Map.of(
                1, new Puzzle(Path.of("Resources", "input1.txt"), new ItemLocationSolver(parser, PI_ITEM_NUMBER)),
                2, new Puzzle(Path.of("Resources", "input2.txt"), new InputCountSolver(parser, PI_ITEM_NUMBER))
        );

        PuzzleRunner runner = new PuzzleRunner(puzzles, new FileInputReader());
        new ConsoleMenu(runner, new Scanner(System.in)).start();
    }
}

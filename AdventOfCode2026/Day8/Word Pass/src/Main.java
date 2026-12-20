import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    private static final long NO_SHIFT = 0;
    private static final long SECURITY_SHIFT = 100_000_000_000_000L;

    public static void main(String[] args) {
        ParametersParser parser = new ParametersParser();
        LetterLocator locator = new LetterLocator();

        Map<Integer, Puzzle> puzzles = Map.of(
                1, new Puzzle(Path.of("Resources", "input1.txt"), new PasswordSolver(parser, locator, NO_SHIFT)),
                2, new Puzzle(Path.of("Resources", "input2.txt"), new PasswordSolver(parser, locator, SECURITY_SHIFT))
        );

        PuzzleRunner runner = new PuzzleRunner(puzzles, new FileInputReader());
        new ConsoleMenu(runner, new Scanner(System.in)).start();
    }
}
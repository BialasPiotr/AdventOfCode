import java.nio.file.Path;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        BoardParser parser = new BoardParser();
        TraceDeducer deducer = new TraceDeducer();
        CircuitRepairer repairer = new CircuitRepairer();
        PrintTimeCalculator calculator = new PrintTimeCalculator();

        Map<Integer, Puzzle> puzzles = Map.of(
                1, new Puzzle(Path.of("Resources", "input1.txt"), new PrintTimeSolver(parser, deducer, calculator)),
                2, new Puzzle(Path.of("Resources", "input2.txt"), new LoopPrintTimeSolver(parser, repairer, calculator))
        );

        PuzzleRunner runner = new PuzzleRunner(puzzles, new FileInputReader());
        new ConsoleMenu(runner, new Scanner(System.in)).start();
    }
}

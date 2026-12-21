import java.util.List;

public class LoopPrintTimeSolver implements PuzzleSolver {

    private final BoardParser parser;
    private final CircuitRepairer repairer;
    private final PrintTimeCalculator calculator;

    public LoopPrintTimeSolver(BoardParser parser, CircuitRepairer repairer, PrintTimeCalculator calculator) {
        this.parser = parser;
        this.repairer = repairer;
        this.calculator = calculator;
    }

    @Override
    public String solve(List<String> lines) {
        Board board = parser.parse(lines);
        repairer.repair(board);
        return String.valueOf(calculator.totalPrintTime(board));
    }
}

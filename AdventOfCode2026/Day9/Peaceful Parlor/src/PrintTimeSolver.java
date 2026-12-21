import java.util.List;

public class PrintTimeSolver implements PuzzleSolver {

    private final BoardParser parser;
    private final TraceDeducer deducer;
    private final PrintTimeCalculator calculator;

    public PrintTimeSolver(BoardParser parser, TraceDeducer deducer, PrintTimeCalculator calculator) {
        this.parser = parser;
        this.deducer = deducer;
        this.calculator = calculator;
    }

    @Override
    public String solve(List<String> lines) {
        Board board = parser.parse(lines);
        deducer.deduce(board);
        return String.valueOf(calculator.totalPrintTime(board));
    }
}

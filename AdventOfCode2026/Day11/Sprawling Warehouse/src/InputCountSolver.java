import java.util.List;

public class InputCountSolver implements PuzzleSolver {

    private final InstructionParser parser;
    private final long itemNumber;

    public InputCountSolver(InstructionParser parser, long itemNumber) {
        this.parser = parser;
        this.itemNumber = itemNumber;
    }

    @Override
    public String solve(List<String> lines) {
        return String.valueOf(parser.parse(lines).countInputsProducing(itemNumber));
    }
}

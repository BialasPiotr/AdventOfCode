import java.util.List;

public class PasswordSolver implements PuzzleSolver {

    private final ParametersParser parser;
    private final LetterLocator locator;
    private final long startShift;

    public PasswordSolver(ParametersParser parser, LetterLocator locator, long startShift) {
        this.parser = parser;
        this.locator = locator;
        this.startShift = startShift;
    }

    @Override
    public String solve(List<String> lines) {
        PasswordParameters parameters = parser.parse(lines);
        long start = parameters.start() + startShift;
        StringBuilder password = new StringBuilder();

        for (int offset = 0; offset < parameters.length(); offset++) {
            password.append(locator.letterAt(parameters.seed(), start + offset));
        }

        return password.toString();
    }
}
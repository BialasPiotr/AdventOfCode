import java.util.Map;

public class PuzzleRunner {

    private final Map<Integer, Puzzle> puzzles;
    private final InputReader inputReader;

    public PuzzleRunner(Map<Integer, Puzzle> puzzles, InputReader inputReader) {
        this.puzzles = puzzles;
        this.inputReader = inputReader;
    }

    public boolean supports(int part) {
        return puzzles.containsKey(part);
    }

    public String run(int part) {
        Puzzle puzzle = puzzles.get(part);
        if (puzzle == null) {
            throw new IllegalArgumentException("No puzzle for part " + part);
        }
        return puzzle.solver().solve(inputReader.read(puzzle.inputPath()));
    }
}
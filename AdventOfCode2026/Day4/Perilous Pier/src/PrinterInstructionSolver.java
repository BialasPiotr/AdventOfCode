import java.util.List;

public class PrinterInstructionSolver implements PuzzleSolver {

    @Override
    public long solve(List<String> lines) {
        return lines.stream()
                .map(Barcode::new)
                .mapToLong(Barcode::shortestPeriod)
                .sum();
    }
}
import java.util.List;

public class JoinedBarcodeSolver implements PuzzleSolver {

    @Override
    public long solve(List<String> lines) {
        return new Barcode(String.join("", lines)).shortestPeriod();
    }
}
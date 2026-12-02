import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class IdFrequencySolver implements PuzzleSolver {

    private static final int SELECTED_COUNT = 3;

    @Override
    public long solve(List<String> lines) {
        Map<Integer, Long> occurrences = lines.stream()
                .map(Integer::parseInt)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return occurrences.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(frequencyOrder()))
                .limit(SELECTED_COUNT)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, (a, b) -> a * b);
    }

    protected abstract Comparator<Long> frequencyOrder();
}
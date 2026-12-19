import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class LinearSystem {

    private final Map<String, LinearEquation> pivots = new HashMap<>();

    public void add(LinearEquation equation) {
        LinearEquation reduced = equation;
        for (String variable : List.copyOf(equation.variables())) {
            if (pivots.containsKey(variable)) {
                reduced = reduced.substitute(variable, pivots.get(variable));
            }
        }

        if (reduced.isEmpty()) {
            if (!reduced.constant().isZero()) {
                throw new IllegalStateException("Contradictory equations");
            }
            return;
        }

        String pivot = reduced.anyVariable();
        LinearEquation definition = reduced.solvedFor(pivot);
        pivots.replaceAll((variable, row) -> row.contains(pivot) ? row.substitute(pivot, definition) : row);
        pivots.put(pivot, definition);
    }

    public Optional<Fraction> valueOf(String variable) {
        return Optional.ofNullable(pivots.get(variable))
                .filter(LinearEquation::isSolved)
                .map(LinearEquation::constant);
    }
}
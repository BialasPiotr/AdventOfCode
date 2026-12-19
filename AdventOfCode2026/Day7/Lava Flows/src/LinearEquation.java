import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public record LinearEquation(Map<String, Fraction> coefficients, Fraction constant) {

    public LinearEquation {
        coefficients = Map.copyOf(coefficients);
    }

    public static LinearEquation equalTo(long constant) {
        return new LinearEquation(Map.of(), Fraction.of(constant));
    }

    public LinearEquation withTerm(String variable, long coefficient) {
        Map<String, Fraction> updated = new HashMap<>(coefficients);
        updated.merge(variable, Fraction.of(coefficient), Fraction::plus);
        return withoutZeros(updated, constant);
    }

    public Set<String> variables() {
        return coefficients.keySet();
    }

    public boolean contains(String variable) {
        return coefficients.containsKey(variable);
    }

    public boolean isEmpty() {
        return coefficients.isEmpty();
    }

    public boolean isSolved() {
        return coefficients.size() == 1;
    }

    public String anyVariable() {
        return coefficients.keySet().iterator().next();
    }

    public LinearEquation solvedFor(String variable) {
        Fraction factor = coefficients.get(variable);
        Map<String, Fraction> scaled = new HashMap<>();
        coefficients.forEach((name, coefficient) -> scaled.put(name, coefficient.dividedBy(factor)));
        return new LinearEquation(scaled, constant.dividedBy(factor));
    }

    public LinearEquation substitute(String variable, LinearEquation definition) {
        Fraction factor = coefficients.get(variable);
        Map<String, Fraction> updated = new HashMap<>(coefficients);
        definition.coefficients.forEach((name, coefficient) ->
                updated.merge(name, coefficient.times(factor).negate(), Fraction::plus));
        return withoutZeros(updated, constant.minus(definition.constant.times(factor)));
    }

    private static LinearEquation withoutZeros(Map<String, Fraction> coefficients, Fraction constant) {
        coefficients.values().removeIf(Fraction::isZero);
        return new LinearEquation(coefficients, constant);
    }
}
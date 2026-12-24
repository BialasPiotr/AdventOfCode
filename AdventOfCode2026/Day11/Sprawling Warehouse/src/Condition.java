@FunctionalInterface
public interface Condition {

    Condition ALWAYS = () -> Interval.EVERYTHING;

    Interval domain();

    default boolean holds(long accumulator) {
        return domain().contains(accumulator);
    }
}

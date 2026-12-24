public record GreaterThanCondition(long threshold) implements Condition {

    @Override
    public Interval domain() {
        return Interval.from(threshold + 1);
    }
}

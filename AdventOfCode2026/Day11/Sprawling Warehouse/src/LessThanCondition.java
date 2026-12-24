public record LessThanCondition(long threshold) implements Condition {

    @Override
    public Interval domain() {
        return Interval.upTo(threshold - 1);
    }
}

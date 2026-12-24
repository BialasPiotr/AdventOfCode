import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public record IntervalSet(List<Interval> intervals) {

    public static IntervalSet of(Collection<Interval> intervals) {
        List<Interval> sorted = intervals.stream()
                .sorted(Comparator.comparingLong(Interval::low))
                .toList();

        List<Interval> merged = new ArrayList<>();
        for (Interval interval : sorted) {
            if (!merged.isEmpty() && interval.low() <= merged.getLast().high() + 1) {
                Interval last = merged.removeLast();
                merged.add(new Interval(last.low(), Math.max(last.high(), interval.high())));
            } else {
                merged.add(interval);
            }
        }

        return new IntervalSet(List.copyOf(merged));
    }

    public long size() {
        return intervals.stream()
                .mapToLong(Interval::size)
                .sum();
    }
}

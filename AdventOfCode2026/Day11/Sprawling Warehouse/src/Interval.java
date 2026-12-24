import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record Interval(long low, long high) {

    public static final Interval EVERYTHING = new Interval(Long.MIN_VALUE, Long.MAX_VALUE);

    public static Interval upTo(long high) {
        return new Interval(Long.MIN_VALUE, high);
    }

    public static Interval from(long low) {
        return new Interval(low, Long.MAX_VALUE);
    }

    public static Interval single(long value) {
        return new Interval(value, value);
    }

    public boolean contains(long value) {
        return low <= value && value <= high;
    }

    public long size() {
        return high - low + 1;
    }

    public Optional<Interval> intersection(Interval other) {
        long commonLow = Math.max(low, other.low);
        long commonHigh = Math.min(high, other.high);
        return commonLow <= commonHigh ? Optional.of(new Interval(commonLow, commonHigh)) : Optional.empty();
    }

    public List<Interval> minus(Interval other) {
        List<Interval> parts = new ArrayList<>();
        if (low < other.low) {
            parts.add(new Interval(low, Math.min(high, other.low - 1)));
        }
        if (high > other.high) {
            parts.add(new Interval(Math.max(low, other.high + 1), high));
        }
        return parts;
    }
}

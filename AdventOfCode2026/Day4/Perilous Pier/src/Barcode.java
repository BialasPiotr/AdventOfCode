import java.util.stream.IntStream;

public record Barcode(String colors) {

    private static final char UNKNOWN = '?';

    public int shortestPeriod() {
        return IntStream.rangeClosed(1, colors.length())
                .filter(this::repeatsWithPeriod)
                .findFirst()
                .orElse(colors.length());
    }

    private boolean repeatsWithPeriod(int period) {
        return IntStream.range(0, period)
                .allMatch(offset -> hasSingleKnownColor(offset, period));
    }

    private boolean hasSingleKnownColor(int offset, int period) {
        return IntStream.iterate(offset, position -> position < colors.length(), position -> position + period)
                .map(colors::charAt)
                .filter(color -> color != UNKNOWN)
                .distinct()
                .count() <= 1;
    }
}
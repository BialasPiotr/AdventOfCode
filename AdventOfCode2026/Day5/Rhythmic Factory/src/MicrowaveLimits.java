public record MicrowaveLimits(int maxPresses, int maxDigits) {

    private static final int UNLIMITED = Integer.MAX_VALUE;

    public static MicrowaveLimits ofPresses(int maxPresses) {
        return new MicrowaveLimits(maxPresses, UNLIMITED);
    }

    public static MicrowaveLimits ofDigits(int maxDigits) {
        return new MicrowaveLimits(UNLIMITED, maxDigits);
    }

    public boolean fitsOnScreen(long value) {
        return String.valueOf(value).length() <= maxDigits;
    }
}
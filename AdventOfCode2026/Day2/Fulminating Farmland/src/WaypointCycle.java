public class WaypointCycle {

    private final String pattern;

    public WaypointCycle(String pattern) {
        this.pattern = pattern;
    }

    public char startColor() {
        return pattern.charAt(0);
    }

    public int distance(char fromColor, char toColor) {
        int steps = Math.floorMod(positionOf(toColor) - positionOf(fromColor), pattern.length());
        return steps == 0 ? pattern.length() : steps;
    }

    private int positionOf(char color) {
        int position = pattern.indexOf(color);
        if (position < 0) {
            throw new IllegalArgumentException("Unknown color: " + color);
        }
        return position;
    }
}
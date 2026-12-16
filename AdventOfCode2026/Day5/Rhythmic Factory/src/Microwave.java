import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Microwave {

    private static final long START_DISPLAY = 0;

    private final List<Button> buttons;
    private final MicrowaveLimits limits;

    public Microwave(List<Button> buttons, MicrowaveLimits limits) {
        this.buttons = List.copyOf(buttons);
        this.limits = limits;
    }

    public Set<Long> reachableValues() {
        Set<Long> reached = new HashSet<>(Set.of(START_DISPLAY));
        Set<Long> frontier = Set.of(START_DISPLAY);

        for (int presses = 0; presses < limits.maxPresses() && !frontier.isEmpty(); presses++) {
            Set<Long> next = new HashSet<>();
            for (long display : frontier) {
                for (Button button : buttons) {
                    long result = pressWithinLimits(button, display);
                    if (reached.add(result)) {
                        next.add(result);
                    }
                }
            }
            frontier = next;
        }

        return reached;
    }

    private long pressWithinLimits(Button button, long display) {
        long result = button.press(display);
        return limits.fitsOnScreen(result) ? result : display;
    }
}
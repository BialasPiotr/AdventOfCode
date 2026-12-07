import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class InstructionPool {

    private final Map<Character, Integer> counts = new HashMap<>();

    public InstructionPool(String program) {
        for (char color : program.toCharArray()) {
            counts.merge(color, 1, Integer::sum);
        }
    }

    public boolean isEmpty() {
        return counts.isEmpty();
    }

    public Set<Character> availableColors() {
        return Set.copyOf(counts.keySet());
    }

    public void take(char color) {
        counts.computeIfPresent(color, (key, count) -> count > 1 ? count - 1 : null);
    }
}
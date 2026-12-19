import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public class LocationResolver {

    private final Map<String, List<LocationRule>> rules = new HashMap<>();
    private final Map<String, Point> known = new HashMap<>();
    private final Set<String> inProgress = new HashSet<>();

    public LocationResolver(List<Instruction> instructions) {
        for (Instruction instruction : instructions) {
            rules.computeIfAbsent(instruction.location(), location -> new ArrayList<>()).add(instruction.rule());
        }
    }

    public Optional<Point> locate(String location) {
        if (known.containsKey(location)) {
            return Optional.of(known.get(location));
        }
        if (!inProgress.add(location)) {
            return Optional.empty();
        }

        Optional<Point> result = rules.getOrDefault(location, List.of()).stream()
                .map(rule -> rule.locate(this))
                .flatMap(Optional::stream)
                .findFirst();

        inProgress.remove(location);
        result.ifPresent(point -> known.put(location, point));
        return result;
    }
}
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class WiringParser {

    private static final String LIGHT_SEPARATOR = "-";
    private static final String CONNECTION_SEPARATOR = ",";

    public List<Wire> parse(List<String> lines) {
        return lines.stream()
                .flatMap(this::parseLine)
                .toList();
    }

    private Stream<Wire> parseLine(String line) {
        String[] parts = line.split(LIGHT_SEPARATOR);
        int light = Integer.parseInt(parts[0]);
        return Arrays.stream(parts[1].split(CONNECTION_SEPARATOR))
                .map(Integer::parseInt)
                .map(other -> new Wire(light, other));
    }
}
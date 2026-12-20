import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ParametersParser {

    private static final String SEPARATOR = ": ";

    public PasswordParameters parse(List<String> lines) {
        Map<String, String> values = lines.stream()
                .map(line -> line.split(SEPARATOR, 2))
                .collect(Collectors.toMap(parts -> parts[0], parts -> parts[1]));

        return new PasswordParameters(
                required(values, "Seed"),
                Long.parseLong(required(values, "Password start")),
                Integer.parseInt(required(values, "Password length")));
    }

    private String required(Map<String, String> values, String key) {
        String value = values.get(key);
        if (value == null) {
            throw new IllegalArgumentException("Missing parameter: " + key);
        }
        return value;
    }
}
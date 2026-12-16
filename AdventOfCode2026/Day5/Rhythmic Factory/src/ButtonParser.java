import java.util.Arrays;
import java.util.List;

public class ButtonParser {

    private static final String REPLACE_SEPARATOR = "->";

    public List<Button> parseAll(List<String> lines) {
        return lines.stream()
                .flatMap(line -> Arrays.stream(line.split("\\s+")))
                .map(this::parse)
                .toList();
    }

    private Button parse(String token) {
        String label = token.substring(1, token.length() - 1);
        return switch (label) {
            case "oct" -> new OctalButton();
            case "bksp" -> new BackspaceButton();
            case String text when text.startsWith("*") -> new MultiplyButton(Long.parseLong(text.substring(1)));
            case String text when text.startsWith("/") -> new DivideButton(Long.parseLong(text.substring(1)));
            case String text when text.contains(REPLACE_SEPARATOR) -> replaceButton(text);
            default -> new AppendButton(label);
        };
    }

    private Button replaceButton(String label) {
        String[] parts = label.split(REPLACE_SEPARATOR);
        return new ReplaceButton(parts[0], parts[1]);
    }
}
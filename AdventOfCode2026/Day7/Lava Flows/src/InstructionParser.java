import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InstructionParser {

    private static final Pattern FIXED = Pattern.compile("(\\w+) is at (-?\\d+),(-?\\d+)");
    private static final Pattern OFFSET = Pattern.compile("(\\w+) is ([+-]\\d+),([+-]\\d+) from (\\w+)");
    private static final Pattern MIDPOINT = Pattern.compile("(\\w+) is between (\\w+) and (\\w+)");

    public List<Instruction> parse(List<String> lines) {
        return lines.stream()
                .map(this::parseLine)
                .toList();
    }

    private Instruction parseLine(String line) {
        Matcher fixed = FIXED.matcher(line);
        if (fixed.matches()) {
            return new Instruction(fixed.group(1), new FixedRule(point(fixed.group(2), fixed.group(3))));
        }

        Matcher offset = OFFSET.matcher(line);
        if (offset.matches()) {
            return new Instruction(offset.group(1), new OffsetRule(offset.group(4), point(offset.group(2), offset.group(3))));
        }

        Matcher midpoint = MIDPOINT.matcher(line);
        if (midpoint.matches()) {
            return new Instruction(midpoint.group(1), new MidpointRule(midpoint.group(2), midpoint.group(3)));
        }

        throw new IllegalArgumentException("Unknown instruction: " + line);
    }

    private Point point(String x, String y) {
        return new Point(Integer.parseInt(x), Integer.parseInt(y));
    }
}
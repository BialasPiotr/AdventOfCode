import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InstructionParser {

    private static final Pattern INSTRUCTION = Pattern.compile(
            "acc = (?:acc \\+ (?<add>-?\\d+)|(?<from>-?\\d+) - acc)(?: if acc (?<comparison>[<>]) (?<threshold>-?\\d+))?");

    public LogisticsProgram parse(List<String> lines) {
        return new LogisticsProgram(lines.stream()
                .map(this::parseLine)
                .toList());
    }

    private Instruction parseLine(String line) {
        Matcher matcher = INSTRUCTION.matcher(line);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Unknown instruction: " + line);
        }
        return new Instruction(operation(matcher), condition(matcher));
    }

    private Operation operation(Matcher matcher) {
        if (matcher.group("add") != null) {
            return new AddOperation(Long.parseLong(matcher.group("add")));
        }
        return new SubtractFromOperation(Long.parseLong(matcher.group("from")));
    }

    private Condition condition(Matcher matcher) {
        String comparison = matcher.group("comparison");
        if (comparison == null) {
            return Condition.ALWAYS;
        }
        long threshold = Long.parseLong(matcher.group("threshold"));
        return comparison.equals("<") ? new LessThanCondition(threshold) : new GreaterThanCondition(threshold);
    }
}

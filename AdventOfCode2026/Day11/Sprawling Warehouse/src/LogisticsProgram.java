import java.util.ArrayList;
import java.util.List;

public class LogisticsProgram {

    private final List<Instruction> instructions;

    public LogisticsProgram(List<Instruction> instructions) {
        this.instructions = List.copyOf(instructions);
    }

    public long run(long input) {
        long accumulator = input;
        for (Instruction instruction : instructions) {
            accumulator = instruction.execute(accumulator);
        }
        return accumulator;
    }

    public long countInputsProducing(long output) {
        IntervalSet targets = IntervalSet.of(List.of(Interval.single(output)));

        for (Instruction instruction : instructions.reversed()) {
            List<Interval> inputs = new ArrayList<>();
            for (Interval target : targets.intervals()) {
                inputs.addAll(instruction.preimage(target));
            }
            targets = IntervalSet.of(inputs);
        }

        return targets.size();
    }
}

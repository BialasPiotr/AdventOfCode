import java.util.ArrayList;
import java.util.List;

public record Instruction(Operation operation, Condition condition) {

    public long execute(long accumulator) {
        return condition.holds(accumulator) ? operation.apply(accumulator) : accumulator;
    }

    public List<Interval> preimage(Interval outputs) {
        List<Interval> inputs = new ArrayList<>();
        operation.preimage(outputs).intersection(condition.domain()).ifPresent(inputs::add);
        inputs.addAll(outputs.minus(condition.domain()));
        return inputs;
    }
}

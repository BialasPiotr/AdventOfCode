import java.util.List;

public record SearchNode(List<Integer> state, int cost, int estimate) {
}

import java.util.Comparator;

public class LeastCommonIdsSolver extends IdFrequencySolver {

    @Override
    protected Comparator<Long> frequencyOrder() {
        return Comparator.naturalOrder();
    }
}
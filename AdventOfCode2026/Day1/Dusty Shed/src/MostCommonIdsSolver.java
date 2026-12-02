import java.util.Comparator;

public class MostCommonIdsSolver extends IdFrequencySolver {

    @Override
    protected Comparator<Long> frequencyOrder() {
        return Comparator.reverseOrder();
    }
}
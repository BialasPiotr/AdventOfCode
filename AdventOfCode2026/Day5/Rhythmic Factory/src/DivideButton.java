public record DivideButton(long divisor) implements Button {

    @Override
    public long press(long display) {
        return display / divisor;
    }
}
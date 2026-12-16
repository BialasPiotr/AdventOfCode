public record MultiplyButton(long factor) implements Button {

    @Override
    public long press(long display) {
        return display * factor;
    }
}
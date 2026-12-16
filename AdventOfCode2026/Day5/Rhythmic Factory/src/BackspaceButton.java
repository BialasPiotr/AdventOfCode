public record BackspaceButton() implements Button {

    @Override
    public long press(long display) {
        return display / 10;
    }
}
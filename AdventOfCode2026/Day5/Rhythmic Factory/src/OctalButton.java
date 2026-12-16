public record OctalButton() implements Button {

    @Override
    public long press(long display) {
        return Long.parseLong(Long.toOctalString(display));
    }
}
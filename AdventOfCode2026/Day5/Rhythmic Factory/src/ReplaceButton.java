public record ReplaceButton(String from, String to) implements Button {

    @Override
    public long press(long display) {
        return Long.parseLong(String.valueOf(display).replace(from, to));
    }
}
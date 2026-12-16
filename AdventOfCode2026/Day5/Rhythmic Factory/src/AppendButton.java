public record AppendButton(String digits) implements Button {

    @Override
    public long press(long display) {
        return Long.parseLong(display + digits);
    }
}
public record SubtractFromOperation(long value) implements Operation {

    @Override
    public long apply(long accumulator) {
        return value - accumulator;
    }

    @Override
    public Interval preimage(Interval outputs) {
        return new Interval(value - outputs.high(), value - outputs.low());
    }
}

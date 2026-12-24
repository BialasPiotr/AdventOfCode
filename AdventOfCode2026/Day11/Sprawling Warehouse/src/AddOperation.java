public record AddOperation(long value) implements Operation {

    @Override
    public long apply(long accumulator) {
        return accumulator + value;
    }

    @Override
    public Interval preimage(Interval outputs) {
        return new Interval(outputs.low() - value, outputs.high() - value);
    }
}

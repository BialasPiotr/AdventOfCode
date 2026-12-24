public interface Operation {

    long apply(long accumulator);

    Interval preimage(Interval outputs);
}

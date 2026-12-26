public record RoomSummary(long[][] doorDistances, long[] fromLeftEdge, long[] toRightEdge, long crossing) {

    public static final long UNREACHABLE = Long.MAX_VALUE / 4;

    public long distance(Side from, Side to) {
        return doorDistances[from.ordinal()][to.ordinal()];
    }

    public long fromLeftEdge(Side door) {
        return fromLeftEdge[door.ordinal()];
    }

    public long toRightEdge(Side door) {
        return toRightEdge[door.ordinal()];
    }
}

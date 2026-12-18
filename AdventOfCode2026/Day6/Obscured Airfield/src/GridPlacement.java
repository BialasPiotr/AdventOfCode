public record GridPlacement(Orientation orientation, Point localReference, Point worldReference) {

    public Point place(Point local) {
        return worldReference.plus(orientation.apply(local.minus(localReference)));
    }
}
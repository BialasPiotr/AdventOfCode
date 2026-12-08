public enum SquareOrientation {

    GRID_ALIGNED {
        @Override
        public boolean allowsEdge(Position edge) {
            return edge.row() == 0 && edge.column() > 0;
        }
    },

    ANY_ROTATION {
        @Override
        public boolean allowsEdge(Position edge) {
            return edge.row() >= 0 && edge.column() > 0;
        }
    };

    public abstract boolean allowsEdge(Position edge);
}
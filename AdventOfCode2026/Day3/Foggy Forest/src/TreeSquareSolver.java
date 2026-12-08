import java.util.List;

public class TreeSquareSolver implements PuzzleSolver {

    private final SquareOrientation orientation;

    public TreeSquareSolver(SquareOrientation orientation) {
        this.orientation = orientation;
    }

    @Override
    public long solve(List<String> lines) {
        Forest forest = new Forest(lines);
        List<Position> trees = forest.treePositions();
        long squares = 0;

        for (Position first : trees) {
            for (Position second : trees) {
                Position edge = second.minus(first);
                if (orientation.allowsEdge(edge) && closesSquare(forest, first, second, edge.rotateClockwise())) {
                    squares++;
                }
            }
        }

        return squares;
    }

    private boolean closesSquare(Forest forest, Position first, Position second, Position side) {
        return forest.hasTree(first.plus(side)) && forest.hasTree(second.plus(side));
    }
}
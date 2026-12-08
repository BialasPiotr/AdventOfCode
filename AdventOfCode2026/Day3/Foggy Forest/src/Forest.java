import java.util.ArrayList;
import java.util.List;

public class Forest {

    private static final char TREE = '#';

    private final List<String> rows;

    public Forest(List<String> rows) {
        this.rows = List.copyOf(rows);
    }

    public List<Position> treePositions() {
        List<Position> trees = new ArrayList<>();
        for (int row = 0; row < rows.size(); row++) {
            for (int column = 0; column < rows.get(row).length(); column++) {
                if (rows.get(row).charAt(column) == TREE) {
                    trees.add(new Position(row, column));
                }
            }
        }
        return trees;
    }

    public boolean hasTree(Position position) {
        int row = position.row();
        int column = position.column();
        return row >= 0
                && row < rows.size()
                && column >= 0
                && column < rows.get(row).length()
                && rows.get(row).charAt(column) == TREE;
    }
}
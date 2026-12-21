import java.util.Set;
import java.util.stream.Collectors;

public class CircuitRepairer {

    public void repair(Board board) {
        Set<Position> traceCells = board.positions().stream()
                .filter(position -> board.tileAt(position).map(Tile::isTrace).orElse(true))
                .collect(Collectors.toSet());

        Circuit circuit = new Circuit(traceCells);
        for (Position cell : traceCells) {
            board.tileAt(cell).ifPresent(tile -> circuit.fixTile(cell, tile));
        }
        circuit.propagate();

        if (!circuit.isComplete()) {
            throw new IllegalStateException("The circuit cannot be fully deduced");
        }

        for (Position cell : traceCells) {
            board.place(cell, Set.of(Tile.withConnections(circuit.connectionsAt(cell))));
        }
    }
}

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GridReconstructor {

    public GridLayout reconstruct(LightNetwork network) {
        List<Integer> corners = network.corners();
        int origin = corners.getFirst();
        Map<Integer, Integer> fromOrigin = network.distancesFrom(origin);

        int side = corners.stream()
                .filter(corner -> corner != origin)
                .mapToInt(fromOrigin::get)
                .min()
                .orElseThrow();

        int neighbourCorner = corners.stream()
                .filter(corner -> fromOrigin.get(corner) == side)
                .findFirst()
                .orElseThrow();
        Map<Integer, Integer> fromNeighbour = network.distancesFrom(neighbourCorner);

        Map<Integer, Point> positions = new HashMap<>();
        for (int light : network.lights()) {
            int toOrigin = fromOrigin.get(light);
            int toNeighbour = fromNeighbour.get(light);
            positions.put(light, new Point((toOrigin - toNeighbour + side) / 2, (toOrigin + toNeighbour - side) / 2));
        }

        return new GridLayout(positions, side);
    }
}
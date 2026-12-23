import java.util.List;
import java.util.Map;

public class ShelterSolver implements PuzzleSolver {

    private final RegionParser parser;
    private final ShelterAssigner assigner;

    public ShelterSolver(RegionParser parser, ShelterAssigner assigner) {
        this.parser = parser;
        this.assigner = assigner;
    }

    @Override
    public String solve(List<String> lines) {
        long product = 1;
        for (Region region : parser.parse(lines)) {
            product = Math.multiplyExact(product, minimumInstructions(region));
        }
        return String.valueOf(product);
    }

    private int minimumInstructions(Region region) {
        List<Position> robots = region.robots();
        List<Position> shelters = region.shelters();
        int[][] distances = new int[robots.size()][shelters.size()];

        for (int robot = 0; robot < robots.size(); robot++) {
            Map<Position, Integer> fromRobot = region.distancesFrom(robots.get(robot));
            for (int shelter = 0; shelter < shelters.size(); shelter++) {
                distances[robot][shelter] = fromRobot.getOrDefault(shelters.get(shelter), ShelterAssigner.UNREACHABLE);
            }
        }

        return assigner.minimumTotalDistance(distances);
    }
}

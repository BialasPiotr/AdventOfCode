import java.util.Arrays;

public class ShelterAssigner {

    public static final int UNREACHABLE = Integer.MAX_VALUE;

    public int minimumTotalDistance(int[][] distances) {
        int robots = distances.length;
        int shelters = robots == 0 ? 0 : distances[0].length;

        int[] best = new int[1 << shelters];
        Arrays.fill(best, UNREACHABLE);
        best[0] = 0;
        int answer = UNREACHABLE;

        for (int usedShelters = 0; usedShelters < best.length; usedShelters++) {
            if (best[usedShelters] == UNREACHABLE) {
                continue;
            }

            int robot = Integer.bitCount(usedShelters);
            if (robot == robots) {
                answer = Math.min(answer, best[usedShelters]);
                continue;
            }

            for (int shelter = 0; shelter < shelters; shelter++) {
                boolean free = (usedShelters & (1 << shelter)) == 0;
                if (free && distances[robot][shelter] != UNREACHABLE) {
                    int next = usedShelters | (1 << shelter);
                    best[next] = Math.min(best[next], best[usedShelters] + distances[robot][shelter]);
                }
            }
        }

        if (answer == UNREACHABLE) {
            throw new IllegalStateException("Not every robot can reach its own shelter");
        }
        return answer;
    }
}

import java.util.ArrayList;
import java.util.List;

public class RegionParser {

    public List<Region> parse(List<String> lines) {
        List<Region> regions = new ArrayList<>();
        List<String> current = new ArrayList<>();

        for (String line : lines) {
            if (line.isEmpty()) {
                addRegion(regions, current);
                current = new ArrayList<>();
            } else {
                current.add(line);
            }
        }
        addRegion(regions, current);

        return regions;
    }

    private void addRegion(List<Region> regions, List<String> rows) {
        if (!rows.isEmpty()) {
            regions.add(new Region(rows));
        }
    }
}

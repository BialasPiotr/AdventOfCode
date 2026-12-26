import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SchematicParser {

    private static final Pattern HEADER = Pattern.compile("Room \"(.)\":");
    private static final int BLOCKS_PER_ROOM = 3;

    public Schematic parse(List<String> lines) {
        List<List<String>> blocks = splitIntoBlocks(lines);
        if (blocks.size() % BLOCKS_PER_ROOM != 0) {
            throw new IllegalArgumentException("Every room needs a header, a template and a layout");
        }

        Map<Character, RoomType> rooms = new HashMap<>();
        for (int index = 0; index < blocks.size(); index += BLOCKS_PER_ROOM) {
            char name = roomName(blocks.get(index));
            rooms.put(name, new RoomType(name, blocks.get(index + 1), blocks.get(index + 2)));
        }
        return new Schematic(rooms);
    }

    private List<List<String>> splitIntoBlocks(List<String> lines) {
        List<List<String>> blocks = new ArrayList<>();
        List<String> current = new ArrayList<>();
        for (String line : lines) {
            if (!line.isEmpty()) {
                current.add(line);
            } else if (!current.isEmpty()) {
                blocks.add(current);
                current = new ArrayList<>();
            }
        }
        if (!current.isEmpty()) {
            blocks.add(current);
        }
        return blocks;
    }

    private char roomName(List<String> block) {
        Matcher header = HEADER.matcher(block.getFirst());
        if (block.size() != 1 || !header.matches()) {
            throw new IllegalArgumentException("Expected a room header but found: " + block.getFirst());
        }
        return header.group(1).charAt(0);
    }
}

import java.util.Map;

public class Schematic {

    private final Map<Character, RoomType> rooms;

    public Schematic(Map<Character, RoomType> rooms) {
        this.rooms = Map.copyOf(rooms);
    }

    public RoomType room(char name) {
        RoomType room = rooms.get(name);
        if (room == null) {
            throw new IllegalArgumentException("Unknown room: " + name);
        }
        return room;
    }
}

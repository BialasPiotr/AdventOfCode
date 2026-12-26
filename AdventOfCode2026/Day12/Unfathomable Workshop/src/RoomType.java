import java.util.List;

public record RoomType(char name, List<String> template, List<String> layout) {

    public RoomType {
        template = List.copyOf(template);
        layout = List.copyOf(layout);
    }
}

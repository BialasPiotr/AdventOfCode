import java.nio.file.Path;
import java.util.List;

public interface InputReader {
    List<String> read(Path path);
}
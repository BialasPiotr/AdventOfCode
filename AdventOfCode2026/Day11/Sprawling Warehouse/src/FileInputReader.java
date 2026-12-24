import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileInputReader implements InputReader {

    @Override
    public List<String> read(Path path) {
        try {
            List<String> lines = withoutOuterBlankLines(Files.readAllLines(path).stream()
                    .map(String::strip)
                    .toList());
            if (lines.isEmpty()) {
                throw new IllegalStateException("Input file is empty: " + path.toAbsolutePath());
            }
            return lines;
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read file: " + path.toAbsolutePath(), e);
        }
    }

    private List<String> withoutOuterBlankLines(List<String> lines) {
        int first = 0;
        while (first < lines.size() && lines.get(first).isEmpty()) {
            first++;
        }
        int last = lines.size();
        while (last > first && lines.get(last - 1).isEmpty()) {
            last--;
        }
        return lines.subList(first, last);
    }
}

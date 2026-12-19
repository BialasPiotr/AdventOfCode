import java.util.Optional;

public interface LocationRule {
    Optional<Point> locate(LocationResolver resolver);
}
import java.util.Optional;

public record FixedRule(Point point) implements LocationRule {

    @Override
    public Optional<Point> locate(LocationResolver resolver) {
        return Optional.of(point);
    }
}
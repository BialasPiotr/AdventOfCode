import java.util.Optional;

public record OffsetRule(String base, Point offset) implements LocationRule {

    @Override
    public Optional<Point> locate(LocationResolver resolver) {
        return resolver.locate(base).map(point -> point.plus(offset));
    }
}
import java.util.Optional;

public record MidpointRule(String first, String second) implements LocationRule {

    @Override
    public Optional<Point> locate(LocationResolver resolver) {
        return resolver.locate(first)
                .flatMap(firstPoint -> resolver.locate(second).map(firstPoint::midpoint));
    }
}
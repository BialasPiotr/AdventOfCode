public record FixedConstraint(String location, Point point) implements LocationConstraint {

    @Override
    public LinearEquation equation(Axis axis) {
        return LinearEquation.equalTo(axis.of(point))
                .withTerm(location, 1);
    }
}
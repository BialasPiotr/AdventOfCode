public record OffsetConstraint(String location, String base, Point offset) implements LocationConstraint {

    @Override
    public LinearEquation equation(Axis axis) {
        return LinearEquation.equalTo(axis.of(offset))
                .withTerm(location, 1)
                .withTerm(base, -1);
    }
}
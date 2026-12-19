public record MidpointConstraint(String location, String first, String second) implements LocationConstraint {

    @Override
    public LinearEquation equation(Axis axis) {
        return LinearEquation.equalTo(0)
                .withTerm(location, 2)
                .withTerm(first, -1)
                .withTerm(second, -1);
    }
}
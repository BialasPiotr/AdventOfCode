public class StringExtender {

    public String extend(String seed, int minimumLength) {
        StringBuilder text = new StringBuilder(seed);

        for (int step = 1; text.length() < minimumLength; step++) {
            String copied = text.substring(step - 1, 2 * step - 1);
            text.append(new StringBuilder(copied).reverse());
        }

        return text.toString();
    }
}
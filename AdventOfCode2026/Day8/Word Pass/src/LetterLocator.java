public class LetterLocator {

    public char letterAt(String seed, long position) {
        long index = position - 1;

        while (index >= seed.length()) {
            long step = stepContaining(seed.length(), index);
            long offset = index - lengthAfter(seed.length(), step - 1);
            index = 2 * step - 2 - offset;
        }

        return seed.charAt((int) index);
    }

    private long stepContaining(int seedLength, long index) {
        long low = 1;
        long high = 1;
        while (lengthAfter(seedLength, high) <= index) {
            high *= 2;
        }

        while (low < high) {
            long middle = (low + high) / 2;
            if (lengthAfter(seedLength, middle) > index) {
                high = middle;
            } else {
                low = middle + 1;
            }
        }

        return low;
    }

    private long lengthAfter(int seedLength, long steps) {
        return seedLength + steps * (steps + 1) / 2;
    }
}
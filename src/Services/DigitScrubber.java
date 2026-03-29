package Services;

import Interfaces.IScrubDigits;

public class DigitScrubber implements IScrubDigits {
    @Override
    public String scrub(String input) throws IllegalArgumentException, NullPointerException {
        if (input == null) {
            throw new NullPointerException("Input cannot be null");
        }
        if (input.isBlank()) {
            throw new IllegalArgumentException("Input cannot be blank");
        }

        StringBuilder sb = new StringBuilder();
        char[] chars = input.toCharArray();
        int n = chars.length;
        int i = 0;

        while (i < n) {
            if (Character.isDigit(chars[i])) {
                int start = i;
                while (i < n && Character.isDigit(chars[i])) {
                    i++;
                }

                boolean isPrice = (i < n && chars[i] == '$');

                for (int k = start; k < i; k++) {
                    sb.append(isPrice ? chars[k] : 'X');
                }
            } else {
                sb.append(chars[i]);
                i++;
            }
        }
        return sb.toString();
    }
}
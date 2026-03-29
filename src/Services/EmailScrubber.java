package Services;

import Interfaces.IScrubEmails;

public class EmailScrubber implements IScrubEmails {
    @Override
    public String scrub(String input) throws IllegalArgumentException, NullPointerException {
        if (input == null) throw new NullPointerException("Input cannot be null");
        if (input.isBlank()) throw new IllegalArgumentException("Input cannot be blank");

        StringBuilder sb = new StringBuilder();
        int n = input.length();
        int i = 0;

        while (i < n) {
            if (isEmailChar(input.charAt(i))) {
                int start = i;
                while (i < n && isEmailChar(input.charAt(i))) {
                    i++;
                }
                String candidate = input.substring(start, i);
                
                int lastValid = candidate.length();
                while (lastValid > 0 && isPunctuation(candidate.charAt(lastValid - 1))) {
                    lastValid--;
                }
                
                String potentialEmail = candidate.substring(0, lastValid);
                String punctuation = candidate.substring(lastValid);

                if (isEmailWord(potentialEmail)) {
                    sb.append("[EMAIL_HIDDEN]");
                    sb.append(punctuation);
                } else {
                    sb.append(candidate);
                }
            } else {
                sb.append(input.charAt(i));
                i++;
            }
        }
        return sb.toString();
    }

    private boolean isEmailChar(char c) {
        return Character.isLetterOrDigit(c) || "@._%+-".indexOf(c) != -1;
    }

    private boolean isEmailWord(String word) {
        int atIndex = word.indexOf('@');
        if (atIndex <= 0 || atIndex >= word.length() - 1) {
            return false;
        }
        
        if (word.indexOf('@', atIndex + 1) != -1) {
            return false;
        }

        int dotIndex = word.lastIndexOf('.');
        return dotIndex > atIndex + 1 && dotIndex < word.length() - 1;
    }

    private boolean isPunctuation(char c) {
        return ".,;!?".indexOf(c) != -1;
    }
}

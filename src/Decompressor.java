public class Decompressor {
    public static String decompressText(String input) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < input.length()) {
            int count = 0;
            if (!Character.isDigit(input.charAt(i))) {
                throw new IllegalArgumentException("Missing repetition count");
            }
            while (i < input.length() && Character.isDigit(input.charAt(i))) {
                count = count * 10 + (input.charAt(i) - '0');
                i++;
            }
            if (i >= input.length()) {
                throw new IllegalArgumentException("Missing character after count");
            }
            char letter;

            if (input.charAt(i) == '\\') {
                i++;

                if (i >= input.length()) {
                    throw new IllegalArgumentException("Incomplete escape sequence");
                }

                letter = input.charAt(i);
                i++;
            } else {
                letter = input.charAt(i);
                i++;
            }
            for (int j = 0; j < count; j++) {
                result.append(letter);
            }
        }
        return result.toString();
    }
}
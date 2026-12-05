public class Compressor {
    public static String compressText(String input) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < input.length()) {
            char letter = input.charAt(i);
            int count = 0;
            while (i < input.length() && input.charAt(i) == letter) {
                count++;
                i++;
            }
            if (Character.isDigit(letter) || letter == '\\') {
                result.append(count);
                result.append('\\');
                result.append(letter);
            } else {
                result.append(count);
                result.append(letter);
            }
        }
        return result.toString();
    }
}

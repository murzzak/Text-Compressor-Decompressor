public class Main {
    public static void main(String[] args) {
        String input = "";
        String result = Compressor.compressText(input);
        System.out.println("Original: " + input);
        System.out.println("Compressed: " + result);
    }
}
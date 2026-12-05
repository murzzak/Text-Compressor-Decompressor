public class Main {
    public static void main(String[] args) {
        String input = "AA111BB";
        String result = Compressor.compressText(input);
        System.out.println("Original: " + input);
        System.out.println("Compress ed: " + result);
    }   
}
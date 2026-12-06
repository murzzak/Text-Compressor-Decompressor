import java.io.IOException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Choose mode:");
        System.out.println("A - Compress");
        System.out.println("B - Decompress");

        String mode = in.nextLine();
        try {
            if (mode.equalsIgnoreCase("A")) {
                String input = FileManager.readFile("raw_input.txt");
                String compressed = Compressor.compressText(input);
                FileManager.writeFile("compressed.txt", compressed);
                String report = CompressionStats.generateReport(input, compressed);
                FileManager.writeFile("stats_output.txt", report);
                System.out.println(report);
            } else if (mode.equalsIgnoreCase("B")) {
                String compressed = FileManager.readFile("compressed.txt");
                String restored = Decompressor.decompressText(compressed);
                FileManager.writeFile("restored.txt", restored);
                System.out.println("Decompression completed!");
                System.out.println("Restored size: " + restored.length() + " characters");
            } else {
                System.out.println("Invalid mode!");
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Decompression error: " + e.getMessage());
        }
    }
}

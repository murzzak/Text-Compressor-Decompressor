import java.io.IOException;
public class Main {
    public static void main(String[] args) {
        try {
            String input = FileManager.readFile("raw_input.txt");

            System.out.println("File content:");
            System.out.println(input);

            FileManager.writeFile("test_output.txt", input);

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}

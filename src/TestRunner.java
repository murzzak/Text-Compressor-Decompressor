import java.io.IOException;
public class TestRunner {
    public static void runAllTests() throws IOException {
        int passed = 0;
        for (int i = 1; i <= 10; i++) {
            String number = String.format("%02d", i);
            String inputPath = "tests/input/test" + number + ".txt";
            String expectedPath = "tests/expected/test" + number + ".txt";
            String input = FileManager.readFile(inputPath);
            String expected = FileManager.readFile(expectedPath);
            String actual = Compressor.compressText(input);
            if (actual.equals(expected)) {
                System.out.println("Test " + number + ": PASS");
                passed++;
            } else {
                System.out.println("Test " + number + ": FAIL");
            }
        }
        System.out.println("Passed: " + passed + "/10");
    }
}
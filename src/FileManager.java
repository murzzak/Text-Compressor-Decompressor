import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class FileManager {
    public static String readFile(String fileName) throws IOException {
        return Files.readString(Path.of(fileName));
    }
    public static void writeFile(String fileName, String content) throws IOException {
        Files.writeString(Path.of(fileName), content);
    }
}
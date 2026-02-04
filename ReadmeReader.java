import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class ReadmeReader {
    public static void main(String[] args) {
        Path path = Path.of("README.md");

        try (Stream<String> stream = Files.lines(path)) {
            stream.forEach(System.out::println);
        } catch (IOException e) {
            System.out.println("Viga faili lugemisel: " + e.getMessage());
        }
    }
}
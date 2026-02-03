import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ReadmeGenerator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Projekti nimi: ");
        String projectName = scanner.nextLine();

        System.out.print("Kirjeldus: ");
        String description = scanner.nextLine();

        System.out.print("Autor: ");
        String author = scanner.nextLine();

        System.out.print("Käivitamise juhised: ");
        String runInstructions = scanner.nextLine();

        String readmeContent =
        "# " + projectName + "\n\n" +
        "## Kirjeldus\n" +
        description + "\n\n" +
        "## Autor\n" +
        author + "\n\n" +
        "## Käivitamine\n" +
        runInstructions + "\n";

        try (FileWriter writer = new FileWriter("README.md")) {
            writer.write(readmeContent);
            System.out.println("README.md fail loodud edukalt!");
        } catch (IOException e) {
            System.out.println("Viga faili kirjutamisel: " + e.getMessage());
        }

        scanner.close();
    }
}
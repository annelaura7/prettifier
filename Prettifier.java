import java.io.*;
import java.nio.file.*;

public class Prettifier {

    public static void main(String[] args) {

        // Kontrollime, kas anti 3 argumenti
        if (args.length != 3) {
            System.err.println("Kasutus:");
            System.err.println("java Prettifier <sisend> <valjund> <lennujaamad>");
            System.exit(1);
        }

        String inputPath = args[0];
        String outputPath = args[1];
        String airportLookupPath = args[2];

        try {
            // Loeme sisendi
            String input = Files.readString(Path.of(inputPath));

            // Loeme lennujaamade faili (nt CSV)
            String airportData = Files.readString(Path.of(airportLookupPath));

            // TODO: siin käib sinu loogika
            String result = prettify(input, airportData);

            // Kirjutame väljundi faili
            Files.writeString(Path.of(outputPath), result);

            System.out.println("Valmis! Väljund salvestatud: " + outputPath);

        } catch (IOException e) {
            System.err.println("Faili lugemisel/kirjutamisel tekkis viga:");
            e.printStackTrace();
        }
    }

    private static String prettify(String input, String airportData) {
        // Näidis - päris loogika saad siia lisada
        return "Töödeldud sisu:\n" + input;
    }
}
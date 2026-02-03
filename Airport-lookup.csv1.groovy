import java.io.*;
import java.util.*;

public class Prettifier {

    public static void main(String[] args) throws IOException {
        String inputFile = args[0];
        String outputFile = args[1];
        String airportFile = args[2];

        // Laeme lennujaamade info mällu
        Map<String, String> airportMap = loadAirports(airportFile);

        // Näide: input -> output
        processTripPlan(inputFile, outputFile, airportMap);
    }

    private static Map<String, String> loadAirports(String fileName) throws IOException {
        Map<String, String> airports = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                // oletame CSV kuju: Kood,Nimi
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    airports.put(parts[0], parts[1]);
                }
            }
        }
        return airports;
    }

    private static void processTripPlan(
        String inputFile,
        String outputFile,
        Map<String, String> airportMap) throws IOException {

        try (
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            BufferedReader bw = new BufferedWriter(new FileWriter(outputFile))
        ) {
            String line;
            while ((line = br.readLine()) != null) {
                // nt asendame lennujaama koodi nimega
                String airportName = airportMap.getOrDefault(line, "Tundmatu lennujaam");
                bw.write(airportName);
                bw.newLine();
            }
        }
        }
}
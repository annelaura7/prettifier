import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AirportLookup {

    private Map<String, String> airportMap = new HashMap<>();

    public AirportLookup(String csvFilePath) throws IOException {
        loadAirports(csvFilePath);
    }

    private void loadAirports(String csvFilePath) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(csvFilePath))) {
            String line;
            br.readLine(); // jätame päiserea vahele

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                String iata = parts[0].trim();
                String icao = parts[1].trim();
                String name = parts[2].trim();

                if (! iata.isEmpty()) {
                    airportMap.put(iata, name);
                }
                if (! icao.isEmpty()) {
                    airportMap.put(icao, name);
                }
            }
        }
    }

    public String getAirportName(String code) {
        return airportMap.getOrDefault(code.toUpperCase(), "Tundmatu lennujaam");
    }
}
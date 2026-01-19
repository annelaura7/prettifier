import java.io.FileWriter;
import java.io.IOException;
class AirportLookupCreator {
    public static void main(String[] args) {
        String fileName = "airport - lookup.csv";
        try (FileWriter writer = new FileWriter(fileName)) {
            // Header
            writer.append("iata_code, icao_code, airport_name, city, country, latitude, longitude\n");

            // Rows
            writer.append("AUH, OMAA, Abu Dhabi rahvusvaheline lennujaam, Abu Dhabi, AÜE, 24.433056, 54.651111\n");
            writer.append("DWC, OMDW, Al Maktomi rahvusvaheline lennujaam, Dubai, AÜE, 24.886111, 55.172222\n");
            writer.append("DXB, OMDB, Dubai rahvusvaheline lennujaam, Dubai, AÜE, 25.252778, 55.364444\n");
            writer.append("CAI, HECA, Kairo rahvusvaheline lennujaam, Kairo, Egiptus, 30.121944444444, 31.405555555556\n");
            writer.append("ZRH, LSZH, Zürichi lennujaam, Kloten, Shveits, 47.464722222222, 8.5491666666667\n");
            writer.append("VIE, LOWW, Viini rahvusvaheline lennujaam, Viin, Austria, 48.110277777778, 16.569722222222\n");
            writer.append("ARN, ESSA, Stockholmi Arlanda lennujaam, Uppsala, Rootsi, 59.651944444444, 17.918611111111\n");
            writer.append("SJJ, LQSA, Sarajevo rahvusvaheline lennujaam, Butmir, Bosnia ja Hertsegoviina, 43.824722222222, 18.331388888889\n");
            writer.append("OSL, ENGM, Oslo Gardermoeni lennujaam, Oslo, Norra, 60.202777777778, 11.083888888889\n");
            writer.append("BCN, LEBL, Barcelona el Prati lennujaam, el Prat de Llobregat, Hispaania, 41.296944, 2.078333\n");
            writer.append("DEN, KDEN, Denveri rahvusvaheline lennujaam, Denver, USA, 0,0\n");
            writer.append("DUB, EIDW, Dublini lennujaam, Dublin, Iirimaa, 53.421388888889, 6.27\n");

            System.out.println("airport - lookup.csv Created successfully!");
        } catch (IOException e) {
            System.err.println("Failed to create file \"" + fileName + "\": " + e.getMessage());
        }
    }
}
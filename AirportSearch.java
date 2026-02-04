import java.util.Map;

public class AirportSearch {

    // Näidisandmed
    private static final Map<String, String> AIRPORTS = Map.of(
        "TLL", "Tallinn Airport",
        "HEL", "Helsinki Airport",
        "RIX", "Riga Airport"
    );

    public static void main(String[] args) {

        try {
            // 1) Vale argumentide arv
            if (args.length != 1) {
                throw new IllegalArgumentException(
                    "Viga: palun sisesta täpselt üks lennujaama kood (nt TLL)"
                );
            }

            String input = args[0];

            // 2) Sisend puudub
            if (input == null || input.trim().isEmpty()) {
                throw new IllegalArgumentException(
                    "Viga: sisend puudub"
                );
            }

            // 4) Vale vorming (IATA kood: 3 suurt tähte)
            if (!input.matches("[A-Z]{3}")) {
                throw new InvalidAirportFormatException(
                    "Viga: lennujaama koodis peab olema 3 suurt tähte (nt TLL)"
                );
            }

            // 3) Lennujaama ei leitud
            String airport = findAirport(input);

            System.out.println("Leitud lennujaam: " + airport);

        } catch (InvalidAirportFormatException |
                AirportNotFoundException |
                IllegalArgumentException e) {

                    System.err.println(e.getMessage());

                } catch (Exception e) {
                    // ootamatud vead
                    System.err.println("Tundmatu viga: " + e.getMessage());
                }
    }

    private static String findAirport(String code)
            throws AirportNotFoundException {

        if (!AIRPORTS.containsKey(code)) {
            throw new AirportNotFoundException(
                "Viga: lennujaama otsingut ei leitud (" + code + ")"
            );
        }

        return AIRPORTS.get(code);
        
        }

    // Static inner classes for custom exceptions
    static class InvalidAirportFormatException extends Exception {
        public InvalidAirportFormatException(String message) {
            super(message);
        }
    }

    static class AirportNotFoundException extends Exception {
        public AirportNotFoundException(String message) {
            super(message);
        }
    }
}
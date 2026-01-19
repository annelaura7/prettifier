import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

class AirportTable {
    public static void main (String[] args) {

        List < Flight > flights = new ArrayList <> ();

        flights.add (new Flight (
            "D82011",
            "Tallinn",
            "Oslo",
            LocalDateTime.of (2026, 1, 11, 19, 30),
            LocalDateTime.of (2026, 1, 11, 20, 00)
        ));

        flights.add (new Flight (
            "LX1317",
            "Tallinn",
            "Zürich",
            LocalDateTime.of (2026, 1, 12, 6, 05),
            LocalDateTime.of (2026, 1, 12, 7, 55)
        ));

        flights.add (new Flight (
            "FR9914",
            "Tallinn",
            "Barcelona",
            LocalDateTime.of (2026, 1, 12, 11, 15),
            LocalDateTime.of (2026, 1, 12, 14, 10)
        ));

        flights.add (new Flight (
            "FR5694",
            "Tallinn",
            "Dublin",
            LocalDateTime.of (2026, 1, 13, 22, 05),
            LocalDateTime.of (2026, 1, 13, 23, 20)
        ));

        printTable (flights);
    }

    private static void printTable ( List < Flight > flights ) {
        System.out.printf (
            "%-8s %-12s %-12s %-18s %-18s%n",
            "Lend", "Algus", "Sihtkoht", "Väljumine", "Saabumine"
        );

        System.out.println ("-----------------------------------------------------------");

        for (Flight flight : flights) {
            System.out.println (flight) ;
        }
    }

    // Flight class used by AirportTable
    static class Flight {
        private final String code;
        private final String origin;
        private final String destination;
        private final LocalDateTime departure;
        private final LocalDateTime arrival;

        Flight(String code, String origin, String destination, LocalDateTime departure, LocalDateTime arrival) {
            this.code = code;
            this.origin = origin;
            this.destination = destination;
            this.departure = departure;
            this.arrival = arrival;
        }

        @Override
        public String toString() {
            return String.format(
                "%-8s %-12s %-12s %-18s %-18s",
                code,
                origin,
                destination,
                departure.toString().replace('T', ' '),
                arrival.toString().replace('T', ' ')
            );
        }
    }
}
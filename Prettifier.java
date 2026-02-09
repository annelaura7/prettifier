import java.io.*;
import java.nio.file.*;
import java.time.*;
import java.time.format.*;
import java.util.*;
import java.util.regex.*;

public class Prettifier {

    // Kasutuse tekst
    private static final String USAGE =
            "itinerary usage:\n" +
            "$ java Prettifier.java ./input.txt ./output.txt ./airport-lookup.csv";

    public static void main(String[] args) {
        try {
            // -h lipp
            if (args.length == 1 && args[0].equals("-h")) {
                System.out.println(USAGE);
                return;
            }

            // Argumentide arv
            if (args.length != 3) {
                System.out.println(USAGE);
                return;
            }

            Path inputPath = Paths.get(args[0]);
            Path outputPath = Paths.get(args[1]);
            Path airportPath = Paths.get(args[2]);

            // Sisendfail
            if (!Files.exists(inputPath)) {
                System.out.println("Input not found");
                return;
            }

            // Lennujaamade lookup
            if (!Files.exists(airportPath)) {
                System.out.println("Airport lookup not found");
                return;
            }

            // Loeme lennujaamad
            AirportLookup lookup = new AirportLookup(airportPath);

            // Loeme sisendi
            String input = Files.readString(inputPath);

            // Töötleme teksti
            String output = prettify(input, lookup);

            // Kirjutame väljundi
            Files.writeString(outputPath, output);

        } catch (AirportLookup.MalformedLookupException e) {
            System.out.println("Airport lookup malformed");
        } catch (IOException e) {
            // vaikne – nõuete järgi muid teateid ei ole vaja
        }
    }

    // Peamine tekstipuhastus
    private static String prettify(String text, AirportLookup lookup) {
        // Vertikaalse whitespace normaliseerimine
        text = text.replaceAll("[\\v\\f\\r]", "\n");

        // Lennujaamad ja linnad
        text = replaceAirports(text, lookup);

        // Kuupäevad ja kellaajad
        text = replaceDatesAndTimes(text);

        // Liigsete tühjade ridade eemaldamine
        text = text.replaceAll("\\n{3,}", "\n\n");

        return text;
    }

    // Asendab lennujaama- ja linnakoodid
    private static String replaceAirports(String text, AirportLookup lookup) {
        Pattern p = Pattern.compile("(\\*)?(##|#)([A-Z]{3,4})");
        Matcher m = p.matcher(text);
        StringBuffer sb = new StringBuffer();

        while (m.find()) {
            boolean city = m.group(1) != null;
            String prefix = m.group(2);
            String code = m.group(3);

            String replacement;
            if (city) {
                replacement = lookup.getCity(code);
            } else {
                replacement = lookup.getAirportName(code);
            }

            if (replacement == null) {
                m.appendReplacement(sb, Matcher.quoteReplacement(m.group()));
            } else {
                m.appendReplacement(sb, Matcher.quoteReplacement(replacement));
            }
        }
        m.appendTail(sb);
        return sb.toString();
    }

    // Asendab kuupäevad ja kellaajad
    private static String replaceDatesAndTimes(String text) {
        Pattern p = Pattern.compile("(D|T12|T24)\\(([^)]+)\\)");
        Matcher m = p.matcher(text);
        StringBuffer sb = new StringBuffer();

        while (m.find()) {
            String type = m.group(1);
            String value = m.group(2);

            try {
                OffsetDateTime odt = OffsetDateTime.parse(value);
                String formatted;

                if (type.equals("D")) {
                    DateTimeFormatter f =
                            DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);
                    formatted = odt.format(f);
                } else if (type.equals("T12")) {
                    DateTimeFormatter f =
                            DateTimeFormatter.ofPattern("hh:mma", Locale.ENGLISH);
                    formatted = odt.format(f) + " (" + formatOffset(odt) + ")";
                } else {
                    DateTimeFormatter f =
                            DateTimeFormatter.ofPattern("HH:mm");
                    formatted = odt.format(f) + " (" + formatOffset(odt) + ")";
                }

                m.appendReplacement(sb, Matcher.quoteReplacement(formatted));
            } catch (Exception e) {
                // vigane kuupäev – jätame muutmata
                m.appendReplacement(sb, Matcher.quoteReplacement(m.group()));
            }
        }

        m.appendTail(sb);
        return sb.toString();
    }

    // Ajavööndi offseti formaat
    private static String formatOffset(OffsetDateTime odt) {
        ZoneOffset offset = odt.getOffset();
        if (offset.equals(ZoneOffset.UTC)) {
            return "+00:00";
        }
        return offset.getId();
    }

    // --- Lennujaamade lookup ---
    static class AirportLookup {
        private final Map<String, String> airportNames = new HashMap<>();
        private final Map<String, String> cities = new HashMap<>();

        AirportLookup(Path csv) throws IOException, MalformedLookupException {
            List<String> lines = Files.readAllLines(csv);
            if (lines.isEmpty()) throw new MalformedLookupException();

            String[] headers = lines.get(0).split(",");
            Map<String, Integer> idx = new HashMap<>();

            for (int i = 0; i < headers.length; i++) {
                idx.put(headers[i].trim(), i);
            }

            // Vajalikud veerud
            String[] required = {
                    "name", "municipality", "icao_code", "iata_code"
            };

            for (String r : required) {
                if (!idx.containsKey(r)) throw new MalformedLookupException();
            }

            for (int i = 1; i < lines.size(); i++) {
                String[] cols = lines.get(i).split(",", -1);

                for (String r : required) {
                    String v = cols[idx.get(r)].trim();
                    if (v.isEmpty()) throw new MalformedLookupException();
                }

                String name = cols[idx.get("name")].trim();
                String city = cols[idx.get("municipality")].trim();
                String icao = cols[idx.get("icao_code")].trim();
                String iata = cols[idx.get("iata_code")].trim();

                airportNames.put(icao, name);
                airportNames.put(iata, name);
                cities.put(icao, city);
                cities.put(iata, city);
            }
        }

        String getAirportName(String code) {
            return airportNames.get(code);
        }

        String getCity(String code) {
            return cities.get(code);
        }

        static class MalformedLookupException extends Exception {
        }
    }
}
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ReisiplaanCli {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println ("Kasutus: java ReisiplaanCli <sisendfail> <valjundfail>");
            System.exit (1);
        }

        Path sisend = Path.of (args[0] );
        Path valjund = Path.of (args[1] );

        try {
            List<String> read = Files.readAllLines (sisend);
            List<String> toodeltud = tootleReisiplaan (read);
            Files.write (valjund, toodeltud);

            System.out.println ("V Valmis! Väljund kirjutatud faili: " + valjund);
        } catch (IOException e) {
            System.err.println ("X Faili töötlemise viga: " + e.getMessage ());
        }

        }

        private static List<String> tootleReisiplaan (List<String> read) {
            List<String> tulemus = new ArrayList<> ();

            for (String rida : read) {
                rida = rida.trim();

                if (rida.isEmpty()) {
                    continue;
                }

                if (rida.toLowerCase() .startsWith("day")) {
                    tulemus.add("");
                    tulemus.add("? " + capitalize(rida));
                } else {
                    tulemus.add(". " + capitalize(rida));
                }
            }

            return tulemus;
        }

        private static String capitalize(String text) {
            if (text.isEmpty()) return text;
            return text.substring(0, 1) .toUpperCase() + text.substring(1);
        }
}
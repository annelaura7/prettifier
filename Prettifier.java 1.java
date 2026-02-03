public class Prettifier {

    public static void main(String[] args) {

        // Kontrolli abi-lippu
        if (args.length == 1 && (args[0].equals("-h") || args[0].equals("--help"))) {

            printUsage();
            return;
        }

        // Siin oleks ülejäänud programmi loogika
        System.out.print("Programmi tegelik töö käib siin...");
    }

    private static void printUsage() {
        System.out.println("Kasutus:");
        System.out.println(" java Prettifier [valikud] <sisendfail>");
        System.out.println();
        System.out.println("Valikud:");
        System.out.println(" -h, --help  Kuvab selle abiinfo");
        System.out.println(" -o  <fail>  Väljundfail");
        System.out.println();
        System.out.println("Näide:");
        System.out.println("  java Prettifier -o out.txt input.txt");
    }
}
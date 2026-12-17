// Tutorial "Dateien", worked example: save and load a bike fleet as CSV.
// Run: java BikeStoreDemo.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

class BikeStoreDemo {

    record Bike(String model, String station, int priceCents) { }

    static void save(List<Bike> bikes, Path file) throws IOException {
        List<String> lines = new ArrayList<>();
        for (Bike b : bikes) {
            lines.add(b.model() + ";" + b.station() + ";" + b.priceCents());
        }
        Files.write(file, lines);
    }

    static List<Bike> load(Path file) throws IOException {
        List<Bike> bikes = new ArrayList<>();
        int lineNumber = 0;
        for (String line : Files.readAllLines(file)) {
            lineNumber++;
            String[] parts = line.split(";");
            if (parts.length != 3) {
                System.out.println("Line " + lineNumber + " skipped: expected 3 columns");
                continue;
            }
            try {
                bikes.add(new Bike(parts[0], parts[1], Integer.parseInt(parts[2])));
            } catch (NumberFormatException e) {
                System.out.println("Line " + lineNumber + " skipped: price is not a number");
            }
        }
        return bikes;
    }

    void main() throws IOException {
        Path file = Path.of("fleet.csv");
        save(List.of(new Bike("Stadtrad", "Bahnhof", 1250),
                     new Bike("Lastenrad", "Hochschule", 2405)), file);

        Files.writeString(file, "Klapprad;Marktplatz;905\nBroken line\nTandem;Bahnhof;abc\n",
                StandardOpenOption.APPEND);                 // simulate a damaged file

        List<Bike> loaded = load(file);
        System.out.println(loaded.size() + " bikes loaded:");
        for (Bike b : loaded) {
            System.out.println("  " + b.model() + " (" + b.priceCents() + " cents)");
        }
        Files.deleteIfExists(file);
    }
}

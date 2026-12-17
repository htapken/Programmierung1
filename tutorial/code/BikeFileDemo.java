// Tutorial "Dateien": write and read a small CSV file with bike data.
// Run: java BikeFileDemo.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

class BikeFileDemo {

    record Bike(String model, String station, int priceCents) { }

    void main() {
        Path file = Path.of("bikes.csv");
        List<String> lines = List.of(
                "Stadtrad;Bahnhof;1250",
                "Lastenrad;Hochschule;2405",
                "Klapprad;Marktplatz;abc");   // wrong on purpose

        try {
            Files.write(file, lines);                       // write
            List<Bike> bikes = new ArrayList<>();
            for (String line : Files.readAllLines(file)) {  // read
                String[] parts = line.split(";");
                try {
                    bikes.add(new Bike(parts[0], parts[1], Integer.parseInt(parts[2])));
                } catch (NumberFormatException e) {
                    System.out.println("Zeile übersprungen (Preis keine Zahl): " + line);
                }
            }
            System.out.println(bikes.size() + " Räder gelesen");
            for (Bike b : bikes) {
                System.out.println(b.model() + " (" + b.priceCents() + " Cent)");
            }
            Files.deleteIfExists(file);
        } catch (IOException e) {
            System.out.println("Dateifehler: " + e.getMessage());
        }
    }
}

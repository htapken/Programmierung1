// Tutorial "Dateien": write and read a small CSV file with media data.
// Run: java MediaFileDemo.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

class MediaFileDemo {

    record Medium(String title, String author, int sizeKb) { }

    void main() {
        Path file = Path.of("media.csv");
        List<String> lines = List.of(
                "Sunrise Loop;Studio Nord;215",
                "Nachtfahrt;Studio Nord;372",
                "Broken Line;Studio Nord;abc");   // wrong on purpose

        try {
            Files.write(file, lines);                       // write
            List<Medium> media = new ArrayList<>();
            for (String line : Files.readAllLines(file)) {  // read
                String[] parts = line.split(";");
                try {
                    media.add(new Medium(parts[0], parts[1], Integer.parseInt(parts[2])));
                } catch (NumberFormatException e) {
                    System.out.println("Zeile übersprungen (Größe keine Zahl): " + line);
                }
            }
            System.out.println(media.size() + " Medien gelesen");
            for (Medium m : media) {
                System.out.println(m.title() + " (" + m.sizeKb() + " KB)");
            }
            Files.deleteIfExists(file);
        } catch (IOException e) {
            System.out.println("Dateifehler: " + e.getMessage());
        }
    }
}

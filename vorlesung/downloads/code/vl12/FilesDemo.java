// Week 12: exceptions and files: saving and loading the media library, reporting broken lines.
// Run: java FilesDemo.java   (Java 25, no further setup needed)

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

class FilesDemo {
    void main() throws IOException {
        try {
            int seconds = Integer.parseInt("abc");
            System.out.println(seconds);
        } catch (NumberFormatException e) {
            System.out.println("Keine Zahl: " + e.getMessage());
        } finally {
            System.out.println("Aufräumen, passiert immer");
        }

        Path file = Files.createTempFile("media", ".csv");
        List<String> lines = List.of(
            "Sunrise Loop;Studio Nord;215",
            "City Timelapse;Film AG;372",
            "Broken Line;ohne Dauer",
            "Bad Duration;Studio Nord;abc"
        );
        Files.write(file, lines);

        List<Medium> library = new ArrayList<>();
        for (String line : Files.readAllLines(file)) {
            try {
                library.add(parse(line));
            } catch (IllegalArgumentException e) {
                System.out.println("Übersprungen: " + e.getMessage());
            }
        }
        System.out.println(library.size() + " Medien geladen");
    }

    static Medium parse(String line) {
        String[] parts = line.split(";");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Falsche Spaltenzahl in '" + line + "'");
        }
        try {
            return new Medium(parts[0], parts[1], Integer.parseInt(parts[2]));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Dauer ist keine Zahl in '" + line + "'", e);
        }
    }
}

record Medium(String title, String artist, int durationSeconds) {
}

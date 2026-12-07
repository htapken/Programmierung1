// Week 7: collections: playlist, duplicate-free set and tag index.
// Run: java CollectionsDemo.java   (Java 25, no further setup needed)

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

class CollectionsDemo {
    void main() {
        Medium sunrise = new Medium("Sunrise Loop", "Studio Nord", 215);
        Medium city = new Medium("City Timelapse", "Film AG", 372);

        List<Medium> playlist = new ArrayList<>();
        playlist.add(sunrise);
        playlist.add(city);
        playlist.add(sunrise);                          // lists allow duplicates
        System.out.println(playlist.size() + " Einträge, erster: " + playlist.get(0).title());
        for (Medium m : playlist) {
            System.out.println(" - " + m.title());
        }

        Optional<Medium> found = findByTitle(playlist, "City Timelapse");
        System.out.println(found.isPresent() ? found.get().artist() : "nicht gefunden");
        System.out.println(findByTitle(playlist, "Unknown").isEmpty());

        Set<Medium> unique = new HashSet<>(playlist);
        System.out.println(unique.size() + " verschiedene Medien");

        Map<String, List<Medium>> byTag = new HashMap<>();
        byTag.computeIfAbsent("chill", k -> new ArrayList<>()).add(sunrise);
        byTag.computeIfAbsent("chill", k -> new ArrayList<>()).add(city);
        byTag.computeIfAbsent("doku", k -> new ArrayList<>()).add(city);
        System.out.println("chill: " + byTag.get("chill").size() + ", doku: " + byTag.get("doku").size());
    }

    static Optional<Medium> findByTitle(List<Medium> media, String title) {
        for (Medium m : media) {
            if (m.title().equals(title)) {
                return Optional.of(m);
            }
        }
        return Optional.empty();                        // explicit "nothing found" instead of null
    }
}

record Medium(String title, String artist, int durationSeconds) {
}

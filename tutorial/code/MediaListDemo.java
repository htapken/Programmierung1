// Tutorial "Listen und Maps": the most important operations with ArrayList and HashMap.
// Run: java MediaListDemo.java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class MediaListDemo {

    record Medium(String title, String author, int sizeKb) { }

    void main() {
        List<Medium> media = new ArrayList<>();
        media.add(new Medium("Sunrise Loop", "Studio Nord", 215));
        media.add(new Medium("Nachtfahrt", "Studio Nord", 372));
        media.add(new Medium("Kurzfilm", "Atelier Süd", 198));

        System.out.println("Anzahl: " + media.size());
        System.out.println("Erstes: " + media.get(0).title());

        int total = 0;
        for (Medium m : media) {                            // for-each
            total += m.sizeKb();
        }
        System.out.println("Gesamtgröße: " + total + " KB");

        media.removeIf(m -> m.sizeKb() < 200);              // remove by condition
        System.out.println("Nach dem Entfernen: " + media.size());

        Map<String, Integer> countByAuthor = new HashMap<>();
        for (Medium m : media) {
            countByAuthor.put(m.author(), countByAuthor.getOrDefault(m.author(), 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : countByAuthor.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

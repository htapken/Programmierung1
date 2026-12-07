// Week 14: quality: documentation, tests and layers (boundary, control, entity).
// Run: java QualityDemo.java   (Java 25, no further setup needed)

import java.util.ArrayList;
import java.util.List;

class QualityDemo {
    void main() {
        Library library = new Library();                // control
        ConsoleView view = new ConsoleView();           // boundary
        library.add(new Medium("Sunrise Loop", 215));   // entity
        library.add(new Medium("City Timelapse", 372));
        view.show(library.longest());

        Library test = new Library();
        check(test.longest() == null, "leere Mediathek hat kein längstes Medium");
        test.add(new Medium("A", 10));
        test.add(new Medium("B", 30));
        check(test.longest().title().equals("B"), "längstes Medium wird gefunden");
        check(test.totalSeconds() == 40, "Summe der Dauern");
    }

    static void check(boolean condition, String message) {
        System.out.println((condition ? "OK     " : "FEHLER ") + message);
    }
}

/** An entry of the media library. */
record Medium(String title, int durationSeconds) {
}

/** Application logic: manages media, knows nothing about the user interface. */
class Library {
    private final List<Medium> media = new ArrayList<>();

    /** Adds a medium to the library. */
    void add(Medium medium) {
        media.add(medium);
    }

    /**
     * Finds the longest medium.
     *
     * @return the longest medium, or null if the library is empty
     */
    Medium longest() {
        Medium best = null;
        for (Medium m : media) {
            if (best == null || m.durationSeconds() > best.durationSeconds()) {
                best = m;
            }
        }
        return best;
    }

    int totalSeconds() {
        int sum = 0;
        for (Medium m : media) {
            sum += m.durationSeconds();
        }
        return sum;
    }
}

/** Presentation: the only class that prints. */
class ConsoleView {
    void show(Medium medium) {
        System.out.println("Längstes Medium: " + medium.title() + " (" + medium.durationSeconds() + " s)");
    }
}

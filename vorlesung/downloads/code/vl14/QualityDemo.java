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
        view.show(library.largest());

        Library test = new Library();
        check(test.largest() == null, "leere Mediathek hat kein größtes Medium");
        test.add(new Medium("A", 10));
        test.add(new Medium("B", 30));
        check(test.largest().title().equals("B"), "größtes Medium wird gefunden");
        check(test.totalKb() == 40, "Summe der Größen");
    }

    static void check(boolean condition, String message) {
        System.out.println((condition ? "OK     " : "FEHLER ") + message);
    }
}

/** An entry of the media library. */
record Medium(String title, int sizeKb) {
}

/** Application logic: manages media, knows nothing about the user interface. */
class Library {
    private final List<Medium> media = new ArrayList<>();

    /** Adds a medium to the library. */
    void add(Medium medium) {
        media.add(medium);
    }

    /**
     * Finds the largest medium.
     *
     * @return the largest medium, or null if the library is empty
     */
    Medium largest() {
        Medium best = null;
        for (Medium m : media) {
            if (best == null || m.sizeKb() > best.sizeKb()) {
                best = m;
            }
        }
        return best;
    }

    int totalKb() {
        int sum = 0;
        for (Medium m : media) {
            sum += m.sizeKb();
        }
        return sum;
    }
}

/** Presentation: the only class that prints. */
class ConsoleView {
    void show(Medium medium) {
        System.out.println("Größtes Medium: " + medium.title() + " (" + medium.sizeKb() + " s)");
    }
}

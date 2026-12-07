package mediathek.app;

import mediathek.model.Medium;

public class Main {
    public static void main(String[] args) {
        Medium m = new Medium("Sunrise Loop", 215);
        System.out.println(m.getTitle() + " " + m.getDuration() + " s");
        // m.durationSeconds = 5;       // compile error: not visible outside the package
        // m.title ...                  // compile error: private
    }
}

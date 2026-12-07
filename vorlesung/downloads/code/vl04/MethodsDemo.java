// Week 4: methods, records and equality.
// Run: java MethodsDemo.java   (Java 25, no further setup needed)

class MethodsDemo {
    void main() {
        System.out.println(formatDuration(215));
        System.out.println(longer(215, 372) + " Sekunden ist länger");

        Medium a = new Medium("Sunrise Loop", "Studio Nord", 215);
        Medium b = new Medium("Sunrise Loop", "Studio Nord", 215);
        System.out.println(a);                          // toString for free
        System.out.println(a.title());                  // accessor, no get-prefix

        System.out.println(a == b);                     // identity: two different objects
        System.out.println(a.equals(b));                // equality: same values
        System.out.println(a.isLongerThan(new Medium("X", "Y", 100)));

        System.out.println(a.describe());
        System.out.println(a.describe(true));

        check(formatDuration(65).equals("1:05"), "65 s ergibt 1:05");
        check(formatDuration(0).equals("0:00"), "0 s ergibt 0:00");
        check(longer(1, 2) == 2, "longer liefert das größere");
    }

    static String formatDuration(int seconds) {
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    static int longer(int first, int second) {
        return first > second ? first : second;
    }

    static void check(boolean condition, String message) {
        System.out.println((condition ? "OK     " : "FEHLER ") + message);
    }
}

record Medium(String title, String artist, int durationSeconds) {
    Medium {                                            // compact constructor validates
        if (durationSeconds < 0) {
            throw new IllegalArgumentException("Dauer darf nicht negativ sein");
        }
    }

    boolean isLongerThan(Medium other) {
        return durationSeconds > other.durationSeconds;
    }

    String describe() {
        return title + " von " + artist;
    }

    String describe(boolean withDuration) {             // overloaded method
        return withDuration ? describe() + " (" + durationSeconds + " s)" : describe();
    }
}

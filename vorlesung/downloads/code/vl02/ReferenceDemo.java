// Lecture 2 (part 2): references, aliasing and null.
// Run: java ReferenceDemo.java   (Java 25, no further setup needed)

class ReferenceDemo {
    void main() {
        Medium a = new Medium("Sunrise Loop", 215);
        Medium b = a;                       // second reference to the SAME object
        b.title = "Sunrise (Remix)";
        System.out.println(a.title);        // prints the changed title

        Medium none = null;                 // a reference without an object
        if (none == null) {
            System.out.println("Die Variable 'none' zeigt auf kein Objekt.");
        }
        // none.title would throw a NullPointerException

        Medium defaultMedium = new Medium("Unbenannt");
        System.out.println(defaultMedium.title + " (" + defaultMedium.durationSeconds + " s)");
    }
}

class Medium {
    String title;
    int durationSeconds;

    Medium(String title, int durationSeconds) {
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    Medium(String title) {
        this(title, 0);                     // calls the other constructor
    }
}

// Week 8: access rights, references and memory (stack and heap).
// Run: java AccessDemo.java   (Java 25, no further setup needed)
// Packages: see the folder pkgdemo (run.sh) in the same download directory.

class AccessDemo {
    void main() {
        Medium m = new Medium("Sunrise Loop", 215);
        m.setDuration(-5);                              // rejected by the class itself
        System.out.println(m.getDuration() + " s");

        Medium original = new Medium("Sunrise Loop", 215);
        Medium alias = original;                        // same object on the heap
        Medium copy = new Medium(original.getTitle(), original.getDuration());
        original.setDuration(300);
        System.out.println(alias.getDuration() + " | " + copy.getDuration());
        System.out.println((alias == original) + " | " + (copy == original));

        Medium[] shelf = {original, copy};
        Medium[] shallow = shelf.clone();               // copies references, not objects
        shelf[0].setDuration(1);
        System.out.println(shallow[0].getDuration());   // sees the change

        int number = 10;
        raise(number);                                  // value is copied
        System.out.println(number);                     // still 10
        raise(original);                                // reference is copied, object is shared
        System.out.println(original.getDuration());
    }

    static void raise(int value) {
        value = value + 1;
    }

    static void raise(Medium medium) {
        medium.setDuration(medium.getDuration() + 1);
    }
}

class Medium {
    private String title;
    private int durationSeconds;

    Medium(String title, int durationSeconds) {
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    String getTitle() {
        return title;
    }

    int getDuration() {
        return durationSeconds;
    }

    void setDuration(int seconds) {
        if (seconds >= 0) {
            this.durationSeconds = seconds;
        }
    }
}

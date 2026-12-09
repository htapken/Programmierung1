// Week 8: access rights, references and memory (stack and heap).
// Run: java AccessDemo.java   (Java 25, no further setup needed)
// Packages: see the folder pkgdemo (run.sh) in the same download directory.

class AccessDemo {
    void main() {
        Medium m = new Medium("Sunrise Loop", 215);
        m.setSizeKb(-5);                              // rejected by the class itself
        System.out.println(m.getSizeKb() + " s");

        Medium original = new Medium("Sunrise Loop", 215);
        Medium alias = original;                        // same object on the heap
        Medium copy = new Medium(original.getTitle(), original.getSizeKb());
        original.setSizeKb(300);
        System.out.println(alias.getSizeKb() + " | " + copy.getSizeKb());
        System.out.println((alias == original) + " | " + (copy == original));

        Medium[] shelf = {original, copy};
        Medium[] shallow = shelf.clone();               // copies references, not objects
        shelf[0].setSizeKb(1);
        System.out.println(shallow[0].getSizeKb());   // sees the change

        int number = 10;
        raise(number);                                  // value is copied
        System.out.println(number);                     // still 10
        raise(original);                                // reference is copied, object is shared
        System.out.println(original.getSizeKb());
    }

    static void raise(int value) {
        value = value + 1;
    }

    static void raise(Medium medium) {
        medium.setSizeKb(medium.getSizeKb() + 1);
    }
}

class Medium {
    private String title;
    private int sizeKb;

    Medium(String title, int sizeKb) {
        this.title = title;
        this.sizeKb = sizeKb;
    }

    String getTitle() {
        return title;
    }

    int getSizeKb() {
        return sizeKb;
    }

    void setSizeKb(int kb) {
        if (kb >= 0) {
            this.sizeKb = kb;
        }
    }
}

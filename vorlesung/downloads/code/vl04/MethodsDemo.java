// Week 4: methods, records and equality.
// Run: java MethodsDemo.java   (Java 25, no further setup needed)

class MethodsDemo {
    void main() {
        System.out.println(formatSize(2150));
        System.out.println(larger(215, 372) + " KB ist größer");

        Medium a = new Medium("Sunrise Loop", "Studio Nord", 215);
        Medium b = new Medium("Sunrise Loop", "Studio Nord", 215);
        System.out.println(a);                          // toString for free
        System.out.println(a.title());                  // accessor, no get-prefix

        System.out.println(a == b);                     // identity: two different objects
        System.out.println(a.equals(b));                // equality: same values
        System.out.println(a.isLargerThan(new Medium("X", "Y", 100)));

        System.out.println(a.describe());
        System.out.println(a.describe(true));

        check(formatSize(1025).equals("1 MB 1 KB"), "1025 KB ergibt 1 MB 1 KB");
        check(formatSize(0).equals("0 MB 0 KB"), "0 KB ergibt 0 MB 0 KB");
        check(larger(1, 2) == 2, "larger liefert das größere");
    }

    static String formatSize(int kb) {
        return kb / 1024 + " MB " + kb % 1024 + " KB";
    }

    static int larger(int first, int second) {
        return first > second ? first : second;
    }

    static void check(boolean condition, String message) {
        System.out.println((condition ? "OK     " : "FEHLER ") + message);
    }
}

record Medium(String title, String author, int sizeKb) {
    Medium {                                            // compact constructor validates
        if (sizeKb < 0) {
            throw new IllegalArgumentException("Größe darf nicht negativ sein");
        }
    }

    boolean isLargerThan(Medium other) {
        return sizeKb > other.sizeKb;
    }

    String describe() {
        return title + " von " + author;
    }

    String describe(boolean withSize) {             // overloaded method
        return withSize ? describe() + " (" + sizeKb + " KB)" : describe();
    }
}

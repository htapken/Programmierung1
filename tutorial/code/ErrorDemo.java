// Tutorial "Fehlermeldungen und Exceptions": three typical runtime errors and how to handle them.
// Run: java ErrorDemo.java
class ErrorDemo {

    static int parseSize(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Größe ist keine Zahl: " + text, e);
        }
    }

    void main() {
        int[] sizes = {215, 372};

        try {
            System.out.println(sizes[2]);                   // wrong index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("1) " + e.getMessage());
        }

        try {
            String title = null;
            System.out.println(title.length());             // null reference
        } catch (NullPointerException e) {
            System.out.println("2) NullPointerException: title ist null");
        }

        try {
            parseSize("abc");                               // own exception with cause
        } catch (IllegalArgumentException e) {
            System.out.println("3) " + e.getMessage() + " | Ursache: " + e.getCause().getClass().getSimpleName());
        } finally {
            System.out.println("finally läuft immer");
        }
    }
}

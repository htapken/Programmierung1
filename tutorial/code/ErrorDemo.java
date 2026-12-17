// Tutorial "Fehlermeldungen und Exceptions": three typical runtime errors and how to handle them.
// Run: java ErrorDemo.java
class ErrorDemo {

    static int parsePrice(String text) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Preis ist keine Zahl: " + text, e);
        }
    }

    void main() {
        int[] prices = {1250, 2405};

        try {
            System.out.println(prices[2]);                  // wrong index
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("1) " + e.getMessage());
        }

        try {
            String model = null;
            System.out.println(model.length());             // null reference
        } catch (NullPointerException e) {
            System.out.println("2) NullPointerException: model ist null");
        }

        try {
            parsePrice("abc");                              // own exception with cause
        } catch (IllegalArgumentException e) {
            System.out.println("3) " + e.getMessage() + " | Ursache: " + e.getCause().getClass().getSimpleName());
        } finally {
            System.out.println("finally läuft immer");
        }
    }
}

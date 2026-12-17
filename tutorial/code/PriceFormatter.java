// Tutorial "JUnit": the class under test. A test class follows in PriceFormatterTest.java.
class PriceFormatter {

    static String format(int cents) {
        if (cents < 0) {
            throw new IllegalArgumentException("price must not be negative: " + cents);
        }
        return String.format("%d,%02d €", cents / 100, cents % 100);
    }

    void main() {
        System.out.println(format(1250));   // 12,50 €
    }
}

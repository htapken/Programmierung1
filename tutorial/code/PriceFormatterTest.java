// Tutorial "JUnit": tests for PriceFormatter (JUnit 5).
// Run in IntelliJ: green arrow next to the class or next to a test method.
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PriceFormatterTest {

    @Test
    void formatsNormalValue() {
        assertEquals("12,50 €", PriceFormatter.format(1250));
    }

    @Test
    void formatsZero() {
        assertEquals("0,00 €", PriceFormatter.format(0));
    }

    @Test
    void padsSingleDigitCents() {
        assertEquals("0,05 €", PriceFormatter.format(5));
    }

    @Test
    void formatsJustBelowOneEuro() {
        assertEquals("0,99 €", PriceFormatter.format(99));
    }

    @Test
    void formatsExactlyOneEuro() {
        assertEquals("1,00 €", PriceFormatter.format(100));
    }

    @Test
    void rejectsNegativePrice() {
        assertThrows(IllegalArgumentException.class, () -> PriceFormatter.format(-1));
    }
}

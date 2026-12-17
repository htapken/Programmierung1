// Tutorial "JUnit": tests for SizeFormatter (JUnit 5).
// Run in IntelliJ: green arrow next to the class or next to a test method.
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SizeFormatterTest {

    @Test
    void formatsNormalValue() {
        assertEquals("2 MB 102 KB", SizeFormatter.format(2150));
    }

    @Test
    void formatsZero() {
        assertEquals("0 MB 0 KB", SizeFormatter.format(0));
    }

    @Test
    void formatsExactlyOneMegabyte() {
        assertEquals("1 MB 0 KB", SizeFormatter.format(1024));
    }

    @Test
    void formatsJustBelowOneMegabyte() {
        assertEquals("0 MB 1023 KB", SizeFormatter.format(1023));
    }

    @Test
    void rejectsNegativeSize() {
        assertThrows(IllegalArgumentException.class, () -> SizeFormatter.format(-1));
    }
}

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FleetTest {

    private Fleet fleet;

    @BeforeEach
    void setUp() {
        fleet = new Fleet();                // a fresh fleet for every test
    }

    @Test
    void emptyFleetHasTotalZero() {
        assertEquals(0, fleet.totalPriceCents());
    }

    @Test
    void totalSumsAllPrices() {
        fleet.add(new Bike("Stadtrad", "Bahnhof", 1250));
        fleet.add(new Bike("Lastenrad", "Hochschule", 2405));
        assertEquals(3655, fleet.totalPriceCents());
    }

    @Test
    void mostExpensiveReturnsHighestPrice() {
        fleet.add(new Bike("Stadtrad", "Bahnhof", 1250));
        fleet.add(new Bike("Lastenrad", "Hochschule", 2405));
        fleet.add(new Bike("Klapprad", "Marktplatz", 905));
        assertEquals("Lastenrad", fleet.mostExpensive().model());
    }

    @Test
    void mostExpensiveOfEmptyFleetThrows() {
        assertThrows(IllegalStateException.class, () -> fleet.mostExpensive());
    }
}

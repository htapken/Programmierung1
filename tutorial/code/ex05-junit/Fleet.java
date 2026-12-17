import java.util.ArrayList;
import java.util.List;

class Fleet {
    private final List<Bike> bikes = new ArrayList<>();

    void add(Bike bike) {
        bikes.add(bike);
    }

    int totalPriceCents() {
        int total = 0;
        for (Bike b : bikes) {
            total += b.priceCents();
        }
        return total;
    }

    Bike mostExpensive() {
        if (bikes.isEmpty()) {
            throw new IllegalStateException("fleet is empty");
        }
        Bike best = bikes.get(0);
        for (Bike b : bikes) {
            if (b.priceCents() > best.priceCents()) {
                best = b;
            }
        }
        return best;
    }
}

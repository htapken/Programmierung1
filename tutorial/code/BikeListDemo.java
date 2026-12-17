// Tutorial "Listen und Maps": the most important operations with ArrayList and HashMap.
// Run: java BikeListDemo.java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class BikeListDemo {

    record Bike(String model, String station, int priceCents) { }

    void main() {
        List<Bike> bikes = new ArrayList<>();
        bikes.add(new Bike("Stadtrad", "Bahnhof", 1250));
        bikes.add(new Bike("Lastenrad", "Hochschule", 2405));
        bikes.add(new Bike("Klapprad", "Bahnhof", 905));

        System.out.println("Anzahl: " + bikes.size());
        System.out.println("Erstes: " + bikes.get(0).model());

        int total = 0;
        for (Bike b : bikes) {                              // for-each
            total += b.priceCents();
        }
        System.out.println("Summe Tagespreise: " + total + " Cent");

        bikes.removeIf(b -> b.priceCents() < 1000);         // remove by condition
        System.out.println("Nach dem Entfernen: " + bikes.size());

        Map<String, Integer> countByStation = new HashMap<>();
        for (Bike b : bikes) {
            countByStation.put(b.station(), countByStation.getOrDefault(b.station(), 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : countByStation.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

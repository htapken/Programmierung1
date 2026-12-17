// Tutorial "Listen und Maps", worked example: statistics and a tag index for the bike fleet.
// Run: java BikeIndexDemo.java
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

class BikeIndexDemo {

    record Bike(String model, String station, int priceCents, List<String> tags) { }

    void main() {
        List<Bike> bikes = new ArrayList<>();
        bikes.add(new Bike("Stadtrad", "Bahnhof", 1250, List.of("city", "alltag")));
        bikes.add(new Bike("Lastenrad", "Hochschule", 2405, List.of("cargo", "familie")));
        bikes.add(new Bike("E-Bike", "Hochschule", 1990, List.of("e-bike", "alltag")));
        bikes.add(new Bike("Klapprad", "Marktplatz", 905, List.of("city")));
        bikes.add(new Bike("Tandem", "Bahnhof", 1500, List.of("familie")));

        // 1) count per station
        Map<String, Integer> countByStation = new TreeMap<>();
        for (Bike b : bikes) {
            countByStation.put(b.station(), countByStation.getOrDefault(b.station(), 0) + 1);
        }
        System.out.println("Per station: " + countByStation);

        // 2) total daily price per station
        Map<String, Integer> priceByStation = new TreeMap<>();
        for (Bike b : bikes) {
            priceByStation.merge(b.station(), b.priceCents(), Integer::sum);
        }
        System.out.println("Cents per station: " + priceByStation);

        // 3) tag index: tag -> models
        Map<String, List<String>> tagIndex = new TreeMap<>();
        for (Bike b : bikes) {
            for (String tag : b.tags()) {
                tagIndex.computeIfAbsent(tag, k -> new ArrayList<>()).add(b.model());
            }
        }
        for (Map.Entry<String, List<String>> e : tagIndex.entrySet()) {
            System.out.println("#" + e.getKey() + ": " + e.getValue());
        }

        // 4) remove cheap bikes, then show what is left
        bikes.removeIf(b -> b.priceCents() < 1000);
        System.out.println("After removeIf: " + bikes.size() + " bikes");
    }
}

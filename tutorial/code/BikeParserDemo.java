// Tutorial "Exceptions", worked example: a parser that reports errors precisely.
// Run: java BikeParserDemo.java
import java.util.ArrayList;
import java.util.List;

class BikeParserDemo {

    record Bike(String model, String station, int priceCents) { }

    static class InvalidBikeException extends RuntimeException {
        InvalidBikeException(String message, Throwable cause) {
            super(message, cause);
        }

        InvalidBikeException(String message) {
            super(message);
        }
    }

    static Bike parse(String line) {
        String[] parts = line.split(";");
        if (parts.length != 3) {
            throw new InvalidBikeException("expected 3 columns but found " + parts.length + ": '" + line + "'");
        }
        int priceCents;
        try {
            priceCents = Integer.parseInt(parts[2].trim());
        } catch (NumberFormatException e) {
            throw new InvalidBikeException("price is not a number: '" + parts[2] + "'", e);
        }
        if (priceCents < 0) {
            throw new InvalidBikeException("price must not be negative: " + priceCents);
        }
        return new Bike(parts[0].trim(), parts[1].trim(), priceCents);
    }

    void main() {
        List<String> lines = List.of(
                "Stadtrad;Bahnhof;1250",
                "Lastenrad;Hochschule",
                "Klapprad;Marktplatz;abc",
                "Tandem;Bahnhof;-5",
                "E-Bike;Hochschule;1990");

        List<Bike> valid = new ArrayList<>();
        List<String> errors = new ArrayList<>();
        for (String line : lines) {
            try {
                valid.add(parse(line));
            } catch (InvalidBikeException e) {
                errors.add(e.getMessage());
            }
        }
        System.out.println(valid.size() + " valid, " + errors.size() + " errors");
        for (String error : errors) {
            System.out.println("  - " + error);
        }
    }
}

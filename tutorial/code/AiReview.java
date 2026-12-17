// Tutorial "KI-Assistenz", worked example: check an AI suggestion with your own tests.
// Run: java AiReview.java
import java.util.List;

class AiReview {

    // Suggestion from an AI assistant for: "average daily price of a list of bikes (cents)"
    static int averageAi(List<Integer> prices) {
        int sum = 0;
        for (int p : prices) {
            sum += p;
        }
        return sum / prices.size();
    }

    // Reviewed version: empty list handled explicitly, result as double
    static double averageReviewed(List<Integer> prices) {
        if (prices.isEmpty()) {
            throw new IllegalArgumentException("prices must not be empty");
        }
        long sum = 0;
        for (int p : prices) {
            sum += p;
        }
        return (double) sum / prices.size();
    }

    static void check(String name, Object expected, Object actual) {
        System.out.println((expected.equals(actual) ? "OK    " : "FAIL  ") + name
                + " (expected " + expected + ", got " + actual + ")");
    }

    void main() {
        // our own checks, written BEFORE looking at the suggestion
        check("normal case", 2.0, (double) averageAi(List.of(1, 2, 3)));
        check("fractional result", 1.5, (double) averageAi(List.of(1, 2)));
        check("large values", 2_000_000_000.0, (double) averageAi(List.of(2_000_000_000, 2_000_000_000)));
        try {
            averageAi(List.of());
            System.out.println("FAIL  empty list should be rejected clearly");
        } catch (ArithmeticException e) {
            System.out.println("FAIL  empty list: unclear ArithmeticException: " + e.getMessage());
        }

        System.out.println("--- reviewed version ---");
        check("normal case", 2.0, averageReviewed(List.of(1, 2, 3)));
        check("fractional result", 1.5, averageReviewed(List.of(1, 2)));
        check("large values", 2_000_000_000.0, averageReviewed(List.of(2_000_000_000, 2_000_000_000)));
    }
}

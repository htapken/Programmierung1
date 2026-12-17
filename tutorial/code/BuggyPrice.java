// Tutorial "Debugger", worked example: formattedPrice() shows a wrong value. Find out why.
// Expected for 2405 cents: "24,05 €"
class BuggyPrice {

    static String formattedPrice(int cents) {
        int euros = cents / 100;
        int rest = cents / 100;            // <- copy-and-paste error: should be %
        return String.format("%d,%02d €", euros, rest);
    }

    void main() {
        System.out.println(formattedPrice(2405));
        System.out.println(formattedPrice(905));
    }
}

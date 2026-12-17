// Tutorial "Debugger": this program contains a logic error on purpose.
// Task: find out with the debugger why the result is wrong.
// Run: java DebugDemo.java
class DebugDemo {

    static int highest(int[] prices) {
        int highest = prices[0];
        for (int i = 1; i < prices.length - 1; i++) {   // <- suspicious line
            if (prices[i] > highest) {
                highest = prices[i];
            }
        }
        return highest;
    }

    void main() {
        int[] prices = {1250, 990, 1590, 2400};
        System.out.println("Höchster Preis: " + highest(prices) + " Cent");   // expected: 2400
    }
}

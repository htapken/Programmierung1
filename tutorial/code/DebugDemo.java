// Tutorial "Debugger": this program contains a logic error on purpose.
// Task: find out with the debugger why the result is wrong.
// Run: java DebugDemo.java
class DebugDemo {

    static int largest(int[] sizes) {
        int largest = sizes[0];
        for (int i = 1; i < sizes.length - 1; i++) {   // <- suspicious line
            if (sizes[i] > largest) {
                largest = sizes[i];
            }
        }
        return largest;
    }

    void main() {
        int[] sizes = {215, 198, 241, 372};
        System.out.println("Größte Datei: " + largest(sizes) + " KB");   // expected: 372
    }
}

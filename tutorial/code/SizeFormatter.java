// Tutorial "JUnit": the class under test. A test class follows in SizeFormatterTest.java.
class SizeFormatter {

    static String format(int kb) {
        if (kb < 0) {
            throw new IllegalArgumentException("size must not be negative: " + kb);
        }
        int megabytes = kb / 1024;
        int rest = kb % 1024;
        return megabytes + " MB " + rest + " KB";
    }

    void main() {
        System.out.println(format(2150));   // 2 MB 102 KB
    }
}

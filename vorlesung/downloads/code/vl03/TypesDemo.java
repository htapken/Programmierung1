// Week 3: data types, expressions and strings, shown with the media library.
// Run: java TypesDemo.java   (Java 25, no further setup needed)

class TypesDemo {
    void main() {
        int sizeKb = 215;
        long fileSizeBytes = 5_300_000_000L;
        double bitrate = 192.5;
        boolean stereo = true;
        char grade = 'A';
        System.out.println(sizeKb + " KB, " + fileSizeBytes + " B, " + bitrate + " kbit/s");

        int big = Integer.MAX_VALUE;
        System.out.println(big + 1);                    // wraps around to a negative number
        System.out.println((long) big + 1);             // correct, because long is wider

        int megabytes = 3000 / 1024;                    // integer division: 2
        double exact = 3000 / 1024.0;                   // floating point: 2.92...
        int rounded = (int) Math.round(exact);          // explicit conversion
        System.out.println(megabytes + " | " + exact + " | " + rounded);

        String title = "Sunrise Loop";
        System.out.println(title.length() + " Zeichen, groß: " + title.toUpperCase());
        System.out.println(title.substring(0, 7) + "|" + title.indexOf("Loop"));
        System.out.println(title.equals("Sunrise Loop"));
        System.out.println(String.format("%d MB %d KB", 2150 / 1024, 2150 % 1024));

        int r = 255, g = 128, b = 0;
        int rgb = (r << 16) | (g << 8) | b;             // three bytes in one int
        System.out.println("Farbe: #" + Integer.toHexString(rgb).toUpperCase());
        System.out.println("Rotanteil: " + ((rgb >> 16) & 0xFF));
    }
}

// Week 3: data types, expressions and strings, shown with the media library.
// Run: java TypesDemo.java   (Java 25, no further setup needed)

class TypesDemo {
    void main() {
        int durationSeconds = 215;
        long fileSizeBytes = 5_300_000_000L;
        double bitrate = 192.5;
        boolean stereo = true;
        char grade = 'A';
        System.out.println(durationSeconds + " s, " + fileSizeBytes + " B, " + bitrate + " kbit/s");

        int big = Integer.MAX_VALUE;
        System.out.println(big + 1);                    // wraps around to a negative number
        System.out.println((long) big + 1);             // correct, because long is wider

        int minutes = 215 / 60;                         // integer division: 3
        double exact = 215 / 60.0;                      // floating point: 3.58...
        int rounded = (int) Math.round(exact);          // explicit conversion
        System.out.println(minutes + " | " + exact + " | " + rounded);

        String title = "Sunrise Loop";
        System.out.println(title.length() + " Zeichen, groß: " + title.toUpperCase());
        System.out.println(title.substring(0, 7) + "|" + title.indexOf("Loop"));
        System.out.println(title.equals("Sunrise Loop"));
        System.out.println(String.format("%d:%02d", 215 / 60, 215 % 60));

        int r = 255, g = 128, b = 0;
        int rgb = (r << 16) | (g << 8) | b;             // three bytes in one int
        System.out.println("Farbe: #" + Integer.toHexString(rgb).toUpperCase());
        System.out.println("Rotanteil: " + ((rgb >> 16) & 0xFF));
    }
}

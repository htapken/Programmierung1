// Exercise sheet 2: starting point. Complete the TODOs in class Medium.
// Run: java MediathekStart.java

class MediathekStart {
    void main() {
        Medium song = new Medium("Sunrise Loop", "Studio Nord", 215);
        System.out.println(song.describe());
        // TODO task 3: create a second medium with the short constructor
        // TODO task 4: provoke and read a NullPointerException
    }
}

class Medium {
    // TODO task 2: attributes title, author, sizeKb
    // TODO task 2: constructor Medium(String title, String author, int sizeKb)
    // TODO task 2: method formattedDuration() returning "m:ss"
    // TODO task 2: method describe()
    // TODO task 3: second constructor Medium(String title, int sizeKb), author = "unbekannt"

    String describe() {
        return "TODO";
    }
}

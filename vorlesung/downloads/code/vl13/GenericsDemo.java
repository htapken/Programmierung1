// Week 13: generics and recursion: a generic shelf and a folder tree walk.
// Run: java GenericsDemo.java   (Java 25, no further setup needed)

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

class GenericsDemo {
    void main() throws IOException {
        Shelf<String> titles = new Shelf<>();
        titles.put("Sunrise Loop");
        titles.put("City Timelapse");
        String first = titles.get(0);                   // no cast needed
        System.out.println(first + " (" + titles.size() + " Einträge)");
        // titles.put(42);                              // compile error: not a String

        System.out.println(largest(List.of(215, 372, 198)));
        System.out.println(largest(List.of("Sunrise", "City", "Beat")));

        System.out.println(countdown(3));

        Path root = Files.createTempDirectory("media");
        Files.createDirectories(root.resolve("music/ambient"));
        Files.createDirectories(root.resolve("video"));
        Files.writeString(root.resolve("music/ambient/sunrise.mp3"), "x");
        Files.writeString(root.resolve("video/city.mp4"), "x");
        printTree(root, 0);
    }

    static class Shelf<T> {
        private final List<T> items = new ArrayList<>();

        void put(T item) {
            items.add(item);
        }

        T get(int index) {
            return items.get(index);
        }

        int size() {
            return items.size();
        }
    }

    static <T extends Comparable<T>> T largest(List<T> values) {
        T best = values.get(0);
        for (T v : values) {
            if (v.compareTo(best) > 0) {
                best = v;
            }
        }
        return best;
    }

    static String countdown(int n) {
        if (n == 0) {                                   // base case ends the recursion
            return "Start!";
        }
        return n + " ... " + countdown(n - 1);          // smaller problem
    }

    static void printTree(Path folder, int depth) throws IOException {
        System.out.println("  ".repeat(depth) + folder.getFileName());
        try (var children = Files.list(folder)) {
            for (Path child : children.sorted().toList()) {
                if (Files.isDirectory(child)) {
                    printTree(child, depth + 1);        // recursive call for sub-folders
                } else {
                    System.out.println("  ".repeat(depth + 1) + child.getFileName());
                }
            }
        }
    }
}

// Week 11: interfaces, enums and lambdas: sorting and filtering the media library.
// Run: java InterfaceDemo.java   (Java 25, no further setup needed)

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class InterfaceDemo {
    void main() {
        List<Medium> library = new ArrayList<>();
        library.add(new Medium("Sunrise Loop", Genre.AMBIENT, 215));
        library.add(new Medium("City Timelapse", Genre.DOCUMENTARY, 372));
        library.add(new Medium("Beat Machine", Genre.ELECTRONIC, 198));

        library.sort(null);                             // uses compareTo: shortest first
        for (Medium m : library) {
            System.out.println(m.title() + " " + m.durationSeconds());
        }

        library.sort(Comparator.comparing(Medium::title));
        System.out.println("Nach Titel: " + library.get(0).title());
        library.sort((a, b) -> b.durationSeconds() - a.durationSeconds());
        System.out.println("Längstes zuerst: " + library.get(0).title());

        List<Medium> ambient = new ArrayList<>();
        for (Medium m : library) {
            if (m.genre() == Genre.AMBIENT) {
                ambient.add(m);
            }
        }
        System.out.println("Ambient: " + ambient.size());

        long longOnes = library.stream().filter(m -> m.durationSeconds() > 200).count();
        System.out.println("Länger als 200 s: " + longOnes);

        Playable p = new Medium("Sunrise Loop", Genre.AMBIENT, 215);
        System.out.println(p.play());
    }
}

enum Genre {
    AMBIENT, DOCUMENTARY, ELECTRONIC
}

interface Playable {
    String play();
}

record Medium(String title, Genre genre, int durationSeconds) implements Playable, Comparable<Medium> {
    @Override
    public String play() {
        return "Spiele " + title + " (" + genre + ")";
    }

    @Override
    public int compareTo(Medium other) {
        return Integer.compare(durationSeconds, other.durationSeconds);
    }
}

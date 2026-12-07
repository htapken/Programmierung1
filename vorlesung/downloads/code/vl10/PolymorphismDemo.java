// Week 10: polymorphism, abstract classes and pattern matching.
// Run: java PolymorphismDemo.java   (Java 25, no further setup needed)

class PolymorphismDemo {
    void main() {
        Medium[] library = {
            new Image("Harbour", 4000, 3000),
            new Audio("Sunrise Loop", 215),
            new Video("City Timelapse", 372)
        };
        for (Medium m : library) {
            System.out.println(m.play());               // the actual class decides
        }

        for (Medium m : library) {
            if (m instanceof Audio audio) {             // test and cast in one step
                System.out.println("Audio mit " + audio.seconds + " Sekunden");
            }
            String label = switch (m) {
                case Image i -> "Bild " + i.title;
                case Audio a -> "Ton " + a.title;
                case Video v -> "Film " + v.title;
                default -> "anderes Medium";
            };
            System.out.println(label);
        }
    }
}

abstract class Medium {
    String title;

    Medium(String title) {
        this.title = title;
    }

    abstract String play();                             // every subclass must implement this

    String describe() {                                 // shared behaviour
        return "Medium " + title;
    }
}

class Image extends Medium {
    int width, height;

    Image(String title, int width, int height) {
        super(title);
        this.width = width;
        this.height = height;
    }

    @Override
    String play() {
        return "Zeige Bild " + title + " (" + width + "x" + height + ")";
    }
}

class Audio extends Medium {
    int seconds;

    Audio(String title, int seconds) {
        super(title);
        this.seconds = seconds;
    }

    @Override
    String play() {
        return "Spiele Ton " + title + " (" + seconds + " s)";
    }
}


class Video extends Medium {
    int seconds;

    Video(String title, int seconds) {
        super(title);
        this.seconds = seconds;
    }

    @Override
    String play() {
        return "Starte Film " + title + " (" + seconds + " s)";
    }
}

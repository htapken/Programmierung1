// Week 1: first look at the idea behind the media library (Mediathek): an algorithm and two objects.
// Run: java FirstSteps.java   (Java 25, no further setup needed)

class FirstSteps {
    void main() {
        int[] seconds = {215, 372, 198, 241};   // durations of four media
        int longest = seconds[0];
        for (int s : seconds) {
            if (s > longest) {
                longest = s;
            }
        }
        System.out.println("Längste Dauer: " + longest + " Sekunden");

        Person anna = new Person("Anna");
        Medium song = new Medium("Sunrise Loop", 215, anna);
        System.out.println(song.title + " gehört " + song.owner.name);
    }
}

class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

class Medium {
    String title;
    int durationSeconds;
    Person owner;

    Medium(String title, int durationSeconds, Person owner) {
        this.title = title;
        this.durationSeconds = durationSeconds;
        this.owner = owner;
    }
}

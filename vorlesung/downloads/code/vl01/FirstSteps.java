// Week 1: first look at the idea behind the media library (Mediathek): an algorithm and two objects.
// Run: java FirstSteps.java   (Java 25, no further setup needed)

class FirstSteps {
    void main() {
        int[] sizes = {215, 372, 198, 241};   // file sizes in KB of four media
        int largest = sizes[0];
        for (int s : sizes) {
            if (s > largest) {
                largest = s;
            }
        }
        System.out.println("Größte Datei: " + largest + " KB");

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
    int sizeKb;
    Person owner;

    Medium(String title, int sizeKb, Person owner) {
        this.title = title;
        this.sizeKb = sizeKb;
        this.owner = owner;
    }
}

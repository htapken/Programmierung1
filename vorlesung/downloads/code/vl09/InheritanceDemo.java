// Week 9: inheritance: Medium becomes Image, Audio and Video.
// Run: java InheritanceDemo.java   (Java 25, no further setup needed)

class InheritanceDemo {
    void main() {
        Image photo = new Image("Harbour", 4000, 3000);
        Audio song = new Audio("Sunrise Loop", 215, 192);
        Video film = new Video("City Timelapse", 372, 1920, 1080);

        System.out.println(photo.describe());
        System.out.println(song.describe());
        System.out.println(film.describe());
        System.out.println(song.title + " ist ein Medium: " + (song instanceof Medium));
    }
}

class Medium {
    String title;

    Medium(String title) {
        this.title = title;
    }

    String describe() {
        return "Medium: " + title;
    }
}

class Image extends Medium {
    int width;
    int height;

    Image(String title, int width, int height) {
        super(title);                                   // base constructor first
        this.width = width;
        this.height = height;
    }

    @Override
    String describe() {
        return "Bild: " + title + " (" + width + "x" + height + ")";
    }
}

class Audio extends Medium {
    int seconds;
    int bitrate;

    Audio(String title, int seconds, int bitrate) {
        super(title);
        this.seconds = seconds;
        this.bitrate = bitrate;
    }

    @Override
    String describe() {
        return super.describe() + ", Audio, " + seconds + " s, " + bitrate + " kbit/s";
    }
}

class Video extends Medium {
    int seconds;
    int width;
    int height;

    Video(String title, int seconds, int width, int height) {
        super(title);
        this.seconds = seconds;
        this.width = width;
        this.height = height;
    }

    @Override
    String describe() {
        return "Film: " + title + " (" + seconds + " s, " + width + "x" + height + ")";
    }
}

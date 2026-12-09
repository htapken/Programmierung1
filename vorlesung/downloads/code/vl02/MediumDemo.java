// Lecture 2: first class of the media library (Mediathek).
// Run: java MediumDemo.java   (Java 25, no further setup needed)

class MediumDemo {
    void main() {
        Medium song = new Medium("Sunrise Loop", "Studio Nord", 215);
        Medium film = new Medium("City Timelapse", "Film AG", 372);

        System.out.println(song.describe());
        System.out.println(film.describe());
    }
}

class Medium {
    String title;
    String author;
    int sizeKb;

    Medium(String title, String author, int sizeKb) {
        this.title = title;
        this.author = author;
        this.sizeKb = sizeKb;
    }

    String formattedSize() {
        int megabytes = sizeKb / 1024;
        int kilobytes = sizeKb % 1024;
        return String.format("%d MB %d KB", megabytes, kilobytes);
    }

    String describe() {
        return title + " von " + author + " (" + formattedSize() + ")";
    }
}

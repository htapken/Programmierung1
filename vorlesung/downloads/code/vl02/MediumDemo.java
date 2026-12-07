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
    String artist;
    int durationSeconds;

    Medium(String title, String artist, int durationSeconds) {
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
    }

    String formattedDuration() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        return String.format("%d:%02d", minutes, seconds);
    }

    String describe() {
        return title + " von " + artist + " (" + formattedDuration() + " min)";
    }
}

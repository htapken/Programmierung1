package mediathek.model;

public class Medium {
    private final String title;
    int durationSeconds;                // package-private: visible inside mediathek.model only

    public Medium(String title, int durationSeconds) {
        this.title = title;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle() {
        return title;
    }

    public int getDuration() {
        return durationSeconds;
    }
}

package mediathek.model;

public class Medium {
    private final String title;
    int sizeKb;                // package-private: visible inside mediathek.model only

    public Medium(String title, int sizeKb) {
        this.title = title;
        this.sizeKb = sizeKb;
    }

    public String getTitle() {
        return title;
    }

    public int getSizeKb() {
        return sizeKb;
    }
}

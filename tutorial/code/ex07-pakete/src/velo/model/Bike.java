package velo.model;

public class Bike {
    private final String model;
    private final int priceCents;

    public Bike(String model, int priceCents) {
        this.model = model;
        this.priceCents = priceCents;
    }

    public String getModel() {
        return model;
    }

    public int getPriceCents() {
        return priceCents;
    }
}

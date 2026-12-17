class Bike {
    String model;
    String station;
    int priceCents;      // price per day in cents

    Bike(String model, String station, int priceCents) {
        this.model = model;
        this.station = station;
        this.priceCents = priceCents;
    }

    String formattedPrice() {
        return priceCents / 100 + "," + String.format("%02d", priceCents % 100) + " €";
    }
}

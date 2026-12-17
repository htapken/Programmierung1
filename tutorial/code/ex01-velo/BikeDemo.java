class BikeDemo {

    void main() {
        Bike city = new Bike("Stadtrad", "Bahnhof", 1250);
        Bike cargo = new Bike("Lastenrad", "Hochschule", 2405);

        System.out.println(city.model + ": " + city.formattedPrice());
        System.out.println(cargo.model + ": " + cargo.formattedPrice());
    }
}

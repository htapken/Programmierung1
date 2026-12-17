package velo.app;

import velo.model.Bike;
import velo.util.PriceFormatter;

public class Main {

    void main() {
        Bike cargo = new Bike("Lastenrad", 2405);
        System.out.println(cargo.getModel() + ": " + PriceFormatter.format(cargo.getPriceCents()));
    }
}

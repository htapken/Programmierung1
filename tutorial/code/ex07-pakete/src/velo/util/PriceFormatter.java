package velo.util;

public class PriceFormatter {

    public static String format(int cents) {
        return String.format("%d,%02d €", cents / 100, cents % 100);
    }
}

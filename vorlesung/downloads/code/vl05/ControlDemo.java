// Week 5: branching and loops: a text menu for the media library.
// Run: java ControlDemo.java   (Java 25, no further setup needed)
// The "keyboard input" is simulated by a text; use System.in for real input.

import java.util.Scanner;

class ControlDemo {
    void main() {
        int seconds = 215;
        if (seconds < 60) {
            System.out.println("Kurzes Medium");
        } else if (seconds < 300) {
            System.out.println("Normales Medium");
        } else {
            System.out.println("Langes Medium");
        }

        String type = "audio";
        String icon = switch (type) {
            case "image" -> "Bild";
            case "audio" -> "Ton";
            case "video" -> "Film";
            default -> "unbekannt";
        };
        System.out.println(type + " -> " + icon);

        int remaining = 215;
        while (remaining > 200) {
            System.out.println("Noch " + remaining + " Sekunden");
            remaining -= 5;
        }

        Scanner in = new Scanner("2\n1\n9\n0\n");       // simulated input
        int choice;
        do {
            System.out.println("1 Liste  2 Hinzufügen  0 Ende");
            choice = in.nextInt();
            switch (choice) {
                case 1 -> System.out.println("  Liste wird angezeigt");
                case 2 -> System.out.println("  Medium wird hinzugefügt");
                case 0 -> System.out.println("  Auf Wiedersehen");
                default -> System.out.println("  Ungültige Eingabe: " + choice);
            }
        } while (choice != 0);
    }
}

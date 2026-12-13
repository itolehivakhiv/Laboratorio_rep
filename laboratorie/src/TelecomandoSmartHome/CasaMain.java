package TelecomandoSmartHome;

import java.util.ArrayList;

public class CasaMain {
    public static void main(String[] args) {
        ArrayList<Accendibile> dispositivi = new ArrayList<>(); // devices
        dispositivi.add(new Lampada("Salotto"));
        dispositivi.add(new Televisore("Samsung"));
        dispositivi.add(new Ventilatore("Camera"));

        System.out.printf("--- Accensione ---%n"); // Turning on
        for (Accendibile d : dispositivi) {
            d.accendi();
        }

        System.out.printf("%n--- Spegnimento ---%n"); // Turning off
        for (Accendibile d : dispositivi) {
            d.spegni();
        }
    }
}
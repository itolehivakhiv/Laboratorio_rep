package garage;

import java.util.ArrayList;

public class Garage {
    public static void main(String[] args) {
        ArrayList<Veicolo> garage = new ArrayList<>();
        garage.add(new Veicolo("Fiat"));
        garage.add(new Auto("Ford", 5));
        garage.add(new Auto("Toyota", 3));

        for (Veicolo v : garage) {
            v.descrivi();
        }
    }
}
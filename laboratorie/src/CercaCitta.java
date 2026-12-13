import java.util.ArrayList;
import java.util.Scanner;

public class CercaCitta { // SearchCity
    public static void main(String[] args) {
        ArrayList<String> citta = new ArrayList<>();
        citta.add("Roma");
        citta.add("Milano");
        citta.add("Trieste");
        citta.add("Napoli");

        System.out.printf("Numero di città nella lista: %d%n", citta.size()); // Number of cities in the list

        Scanner cin = new Scanner(System.in);
        System.out.printf("Cerca una città: "); // Search for a city
        String ricerca = cin.nextLine().trim();

        boolean trovato = false;
        for (String c : citta) {
            if (c.equalsIgnoreCase(ricerca)) {
                trovato = true;
                break;
            }
        }

        if (trovato) {
            System.out.printf("Città trovata!%n"); // City found!
        } else {
            System.out.printf("Città non presente.%n"); // City not present.
        }

        cin.close();
    }
}
package Ristorante;

import java.util.ArrayList;
import java.util.Scanner;

public class GestioneRistorante { // Restaurant
    public static void main(String[] args) {
        ArrayList<Piatto> menu = new ArrayList<>();
        menu.add(new Pizza("Margherita", 7.5, false));
        menu.add(new Bevanda("Acqua", 2.0, 500));

        Scanner cin = new Scanner(System.in);
        cin.useLocale(java.util.Locale.US);

        int scelta;
        do {
            System.out.printf("%n--- MENU ---%n");
            System.out.printf("1) Aggiungi Pizza%n");   // Add Pizza
            System.out.printf("2) Aggiungi Bevanda%n"); // Add Drink
            System.out.printf("3) Mostra menu%n");      // Show menu
            System.out.printf("4) Cerca per nome%n");   // Search by name
            System.out.printf("5) Mostra piatto più caro%n"); // Show most expensive dish
            System.out.printf("0) Esci%n");             // Exit
            System.out.printf("Scelta: ");
            scelta = cin.nextInt();
            cin.nextLine();

            switch (scelta) {
                case 1:
                    System.out.printf("Nome pizza: ");
                    String nomePizza = cin.nextLine();
                    System.out.printf("Prezzo: ");
                    double prezzoPizza = cin.nextDouble();
                    cin.nextLine();
                    System.out.printf("Senza glutine? (s/n): ");
                    String risposta = cin.nextLine().trim();
                    boolean senzaGlutine = risposta.equalsIgnoreCase("s");
                    menu.add(new Pizza(nomePizza, prezzoPizza, senzaGlutine));
                    break;
                case 2:
                    System.out.printf("Nome bevanda: ");
                    String nomeBevanda = cin.nextLine();
                    System.out.printf("Prezzo: ");
                    double prezzoBevanda = cin.nextDouble();
                    cin.nextLine();
                    System.out.printf("Millilitri: ");
                    int ml = cin.nextInt();
                    cin.nextLine();
                    menu.add(new Bevanda(nomeBevanda, prezzoBevanda, ml));
                    break;
                case 3:
                    System.out.printf("%n--- MENU ATTUALE ---%n"); // Current menu
                    double somma = 0;
                    int countPizza = 0;
                    for (Piatto p : menu) {
                        p.stampaDettagli();
                        somma += p.getPrezzo();
                        if (p instanceof Pizza) {
                            countPizza++;
                        }
                    }
                    System.out.printf("Totale elementi: %d%n", menu.size()); // Total items
                    if (menu.size() > 0) {
                        System.out.printf("Prezzo medio: %.2f%n", (somma / menu.size())); // Average price
                    }
                    System.out.printf("Numero di pizze: %d%n", countPizza); // Number of pizzas
                    break;
                case 4:
                    System.out.printf("Parola chiave: ");
                    String keyword = cin.nextLine().trim();
                    boolean trovato = false;
                    for (Piatto p : menu) {
                        if (p.getNome().toLowerCase().contains(keyword.toLowerCase())) {
                            p.stampaDettagli();
                            trovato = true;
                        }
                    }
                    if (!trovato) {
                        System.out.printf("Nessun piatto trovato.%n"); // No dish found
                    }
                    break;
                case 5:
                    if (menu.isEmpty()) {
                        System.out.printf("Menu vuoto!%n"); // Empty menu
                    } else {
                        Piatto piuCaro = menu.get(0);
                        for (Piatto p : menu) {
                            if (p.getPrezzo() > piuCaro.getPrezzo()) {
                                piuCaro = p;
                            }
                        }
                        System.out.printf("Piatto più caro:%n"); // Most expensive dish
                        piuCaro.stampaDettagli();
                    }
                    break;
                case 0:
                    System.out.printf("Arrivederci!%n"); // Goodbye
                    break;
                default:
                    System.out.printf("Scelta non valida.%n"); // Invalid choice
            }
        } while (scelta != 0);

        cin.close();
    }
}
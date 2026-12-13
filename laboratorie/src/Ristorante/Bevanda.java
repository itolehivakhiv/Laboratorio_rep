package Ristorante;

public class Bevanda extends Piatto { // Drink
    private int ml;

    public Bevanda(String nome, double prezzo, int ml) {
        super(nome, prezzo);
        this.ml = ml; // milliliters
    }

    @Override
    public void stampaDettagli() {
        System.out.printf("[Bevanda] %s - %.2f euro (%d ml)%n", nome, prezzo, ml);
    }
}
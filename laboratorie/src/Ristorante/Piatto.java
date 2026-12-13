package Ristorante;

public class Piatto { // Dish
    protected String nome;
    protected double prezzo;

    public Piatto(String nome, double prezzo) {
        this.nome = nome;
        setPrezzo(prezzo);
    }

    public void setPrezzo(double prezzo) {
        if (prezzo > 0) {
            this.prezzo = prezzo;
        } else {
            System.out.printf("Prezzo non valido!%n"); // Invalid price!
        }
    }

    public String getNome() {
        return nome;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void stampaDettagli() {
        System.out.printf("%s - %.2f euro%n", nome, prezzo);
    }
}
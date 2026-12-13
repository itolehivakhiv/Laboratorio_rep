package Ristorante;

public class Pizza extends Piatto {
    private boolean senzaGlutine;

    public Pizza(String nome, double prezzo, boolean senzaGlutine) {
        super(nome, prezzo);
        this.senzaGlutine = senzaGlutine; // gluten-free
    }

    @Override
    public void stampaDettagli() {
        String tipo = senzaGlutine ? "(Senza glutine)" : "(Normale)";
        System.out.printf("[Pizza] %s - %.2f euro %s%n", nome, prezzo, tipo);
    }
}
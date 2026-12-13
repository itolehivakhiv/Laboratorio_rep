package model;

public class ProdottoDigitale extends Prodotto {
    private double dimensioneMB;

    public ProdottoDigitale(String nome, double prezzo, int quantitaDisponibile, double dimensioneMB) {
        super(nome, prezzo, quantitaDisponibile);
        this.dimensioneMB = dimensioneMB;
    }

    public double getDimensioneMB() { return dimensioneMB; }

    @Override
    public String descrivi() {
        return String.format("[Digitale] %s - %.1f MB", super.descrivi(), dimensioneMB);
    }
}
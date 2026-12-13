package model;

public class ProdottoElettronico extends Prodotto {
    private int mesiGaranzia;
    private final double IVA = 0.22; // 22% VAT constant

    public ProdottoElettronico(String nome, double prezzo, int quantitaDisponibile, int mesiGaranzia) {
        super(nome, prezzo, quantitaDisponibile);
        this.mesiGaranzia = mesiGaranzia;
    }

    public int getMesiGaranzia() { return mesiGaranzia; }

    @Override
    public double calcolaPrezzoFinale() {
        return prezzo * (1 + IVA);
    }

    @Override
    public String descrivi() {
        return String.format("[Elettronico] %s - Garanzia: %d mesi", super.descrivi(), mesiGaranzia);
    }
}
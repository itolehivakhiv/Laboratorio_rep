package model;

public class ProdottoAlimentare extends Prodotto {
    private String dataScadenza;

    public ProdottoAlimentare(String nome, double prezzo, int quantitaDisponibile, String dataScadenza) {
        super(nome, prezzo, quantitaDisponibile);
        this.dataScadenza = dataScadenza;
    }

    public String getDataScadenza() { return dataScadenza; }

    @Override
    public double calcolaPrezzoFinale() {
        if (quantitaDisponibile > 10) {
            return prezzo * 0.80; // 20% discount
        }
        return prezzo;
    }

    @Override
    public String descrivi() {
        return String.format("[Alimentare] %s - Scadenza: %s", super.descrivi(), dataScadenza);
    }
}
package model;

public class Prodotto {
    protected String nome;
    protected double prezzo;
    protected int quantitaDisponibile;

    public Prodotto(String nome, double prezzo, int quantitaDisponibile) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome non può essere vuoto"); // Name cannot be empty
        }
        if (prezzo < 0) {
            throw new IllegalArgumentException("Prezzo non può essere negativo"); // Price cannot be negative
        }
        if (quantitaDisponibile < 0) {
            throw new IllegalArgumentException("Quantità non può essere negativa"); // Quantity cannot be negative
        }
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantitaDisponibile = quantitaDisponibile; //  available quantity
    }

    public String getNome() { return nome; }
    public double getPrezzo() { return prezzo; }
    public int getQuantitaDisponibile() { return quantitaDisponibile; }

    public void setQuantitaDisponibile(int q) {
        if (q < 0) throw new IllegalArgumentException("Quantità non valida"); // Invalid quantity
        this.quantitaDisponibile = q;
    }

    public double calcolaPrezzoFinale() {
        return prezzo;
    }

    public String descrivi() {
        return String.format("%s - %.2f euro (Disponibili: %d)", nome, prezzo, quantitaDisponibile);
    }

    @Override
    public String toString() {
        return descrivi();
    }
}
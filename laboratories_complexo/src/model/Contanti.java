package model;

public class Contanti implements Pagabile {
    private double saldoDisponibile;

    public Contanti(double saldoDisponibile) {
        if (saldoDisponibile < 0) {
            throw new IllegalArgumentException("Saldo non valido"); // Invalid balance
        }
        this.saldoDisponibile = saldoDisponibile;
    }

    @Override
    public boolean paga(double importo) {
        if (saldoDisponibile >= importo) {
            saldoDisponibile -= importo;
            return true;
        }
        return false;
    }

    @Override
    public String getTipoPagamento() {
        return "Contanti";
    }
}
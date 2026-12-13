package model;

public class PayPal implements Pagabile {
    private String email;
    private double saldo;

    public PayPal(String email, double saldo) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email non valida");
        }
        if (saldo < 0) {
            throw new IllegalArgumentException("Saldo non valido");
        }
        this.email = email;
        this.saldo = saldo;
    }

    @Override
    public boolean paga(double importo) {
        if (saldo >= importo) {
            saldo -= importo;
            return true;
        }
        return false;
    }

    @Override
    public String getTipoPagamento() {
        return "PayPal";
    }
}
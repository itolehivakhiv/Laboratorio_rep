package model;

public class CartaDiCredito implements Pagabile {
    private String titolare;
    private double limiteSpesa;
    private double speso;

    public CartaDiCredito(String titolare, double limiteSpesa) {
        if (titolare == null || titolare.trim().isEmpty()) {
            throw new IllegalArgumentException("Titolare non valido");
        }
        if (limiteSpesa < 0) {
            throw new IllegalArgumentException("Limite non valido");
        }
        this.titolare = titolare;
        this.limiteSpesa = limiteSpesa;
        this.speso = 0;
    }

    @Override
    public boolean paga(double importo) {
        if (speso + importo <= limiteSpesa) {
            speso += importo;
            return true;
        }
        return false;
    }

    @Override
    public String getTipoPagamento() {
        return "Carta di Credito";
    }
}
package model;

//  Payable
public interface Pagabile {
    boolean paga(double importo);
    String getTipoPagamento();
}
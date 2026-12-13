import model.*;
import service.NegozioService;
import java.util.Scanner;
import java.util.InputMismatchException;

// "Negozio" = Store
public class Main {
    public static void main(String[] args) {
        NegozioService negozio = new NegozioService();
        negozio.aggiungiProdotto(new ProdottoAlimentare("Pasta", 1.50, 20, "2026-01-01"));
        negozio.aggiungiProdotto(new ProdottoElettronico("Cuffie", 50.00, 5, 24));
        negozio.aggiungiProdotto(new ProdottoDigitale("Ebook", 10.00, 999, 5.5));

        Scanner cin = new Scanner(System.in);
        cin.useLocale(java.util.Locale.US);

        int scelta = -1;
        do {
            System.out.printf("%n--- NEGOZIO ---%n");
            System.out.printf("1) Visualizza inventario%n");
            System.out.printf("2) Cerca prodotto%n");
            System.out.printf("3) Aggiungi al carrello%n");
            System.out.printf("4) Visualizza carrello%n");
            System.out.printf("5) Checkout%n");
            System.out.printf("0) Esci%n");
            System.out.printf("Scelta: ");

            try {
                scelta = cin.nextInt();
                cin.nextLine();

                switch (scelta) {
                    case 1:
                        for (int i = 0; i < negozio.getInventario().size(); i++) {
                            System.out.printf("%d) %s%n", i, negozio.getInventario().get(i).descrivi());
                        }
                        System.out.printf("Elettronici in negozio: %d%n", negozio.contaProdottiElettronici());
                        break;
                    case 2:
                        System.out.printf("Parola chiave: ");
                        String kw = cin.nextLine().trim().toLowerCase();
                        boolean trovato = false;
                        for (Prodotto p : negozio.getInventario()) {
                            if (p.getNome().toLowerCase().contains(kw)) {
                                System.out.printf("%s%n", p.descrivi());
                                trovato = true;
                            }
                        }
                        if (!trovato) System.out.printf("Nessun prodotto trovato.%n");
                        break;
                    case 3:
                        System.out.printf("Indice prodotto: ");
                        int idx = cin.nextInt();
                        System.out.printf("Quantità: ");
                        int q = cin.nextInt();
                        negozio.aggiungiAlCarrello(idx, q);
                        System.out.printf("Aggiunto al carrello.%n");
                        break;
                    case 4:
                        if (negozio.getCarrello().isEmpty()) {
                            System.out.printf("Carrello vuoto.%n");
                        } else {
                            for (Prodotto p : negozio.getCarrello()) {
                                System.out.printf("%s%n", p.descrivi());
                            }
                            System.out.printf("Totale: %.2f euro%n", negozio.calcolaTotaleCarrello());
                        }
                        break;
                    case 5:
                        if (negozio.getCarrello().isEmpty()) {
                            System.out.printf("Carrello vuoto.%n");
                            break;
                        }
                        System.out.printf("Metodo di pagamento:%n");
                        System.out.printf("1) Contanti  2) Carta  3) PayPal%n");
                        int pm = cin.nextInt();
                        cin.nextLine();
                        Pagabile pagamento = null;
                        if (pm == 1) pagamento = new Contanti(100);
                        else if (pm == 2) pagamento = new CartaDiCredito("Mario", 200);
                        else if (pm == 3) pagamento = new PayPal("a@b.c", 150);

                        if (pagamento == null) {
                            System.out.printf("Metodo non valido.%n");
                            break;
                        }
                        double totale = negozio.calcolaTotaleCarrello();
                        if (pagamento.paga(totale)) {
                            System.out.printf("Pagamento riuscito con %s%n", pagamento.getTipoPagamento());
                            negozio.svuotaCarrello();
                        } else {
                            System.out.printf("Pagamento fallito.%n");
                        }
                        break;
                    case 0:
                        System.out.printf("Arrivederci!%n");
                        break;
                    default:
                        System.out.printf("Scelta non valida.%n");
                }
            } catch (InputMismatchException e) {
                System.out.printf("Errore: inserisci un numero valido.%n");
                cin.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.printf("Errore: %s%n", e.getMessage());
            } catch (IndexOutOfBoundsException e) {
                System.out.printf("Errore: indice non valido.%n");
            }
        } while (scelta != 0);

        cin.close();
    }
}
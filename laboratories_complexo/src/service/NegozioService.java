package service;

import model.*;
import java.util.ArrayList;

public class NegozioService {
    private ArrayList<Prodotto> inventario;
    private ArrayList<Prodotto> carrello;

    public NegozioService() {
        inventario = new ArrayList<>();
        carrello = new ArrayList<>();
    }

    public void aggiungiProdotto(Prodotto p) {
        inventario.add(p);
    }

    public ArrayList<Prodotto> getInventario() { return inventario; }
    public ArrayList<Prodotto> getCarrello() { return carrello; }

    public void aggiungiAlCarrello(int indice, int quantita) {
        if (indice < 0 || indice >= inventario.size()) {
            throw new IndexOutOfBoundsException("Indice non valido"); // Invalid index
        }
        Prodotto p = inventario.get(indice);

        if (!(p instanceof ProdottoDigitale)) {
            if (quantita > p.getQuantitaDisponibile()) {
                throw new IllegalArgumentException("Quantità richiesta supera lo stock");
            }
            p.setQuantitaDisponibile(p.getQuantitaDisponibile() - quantita);
        }

        for (int i = 0; i < quantita; i++) {
            carrello.add(p);
        }
    }

    public double calcolaTotaleCarrello() {
        double totale = 0;
        for (Prodotto p : carrello) {
            totale += p.calcolaPrezzoFinale();
        }
        return totale;
    }

    public void svuotaCarrello() {
        carrello.clear();
    }

    public int contaProdottiElettronici() {
        int count = 0;
        for (Prodotto p : inventario) {
            if (p instanceof ProdottoElettronico) {
                count++;
            }
        }
        return count;
    }
}
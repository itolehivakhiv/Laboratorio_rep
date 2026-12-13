package garage;

public class Veicolo { // Vehicle
    protected String marca;

    public Veicolo(String marca) {
        this.marca = marca;
    }

    public String getMarca() {
        return marca;
    }

    public void descrivi() {
        System.out.printf("Veicolo marca: %s%n", marca); // Vehicle brand: [brand]
    }
}
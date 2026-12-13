package TelecomandoSmartHome;

public class Televisore implements Accendibile {
    private String marca;

    public Televisore(String marca) {
        this.marca = marca;
    }

    @Override
    public void accendi() {
        System.out.printf("TV %s accesa.%n", marca); // TV [brand] on.
    }

    @Override
    public void spegni() {
        System.out.printf("TV %s spenta.%n", marca); // TV [brand] off.
    }
}
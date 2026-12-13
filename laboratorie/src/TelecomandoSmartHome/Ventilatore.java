package TelecomandoSmartHome;

public class Ventilatore implements Accendibile {
    private String posizione;

    public Ventilatore(String posizione) {
        this.posizione = posizione;
    }

    @Override
    public void accendi() {
        System.out.printf("Ventilatore in %s acceso.%n", posizione); // Fan in [position] on.
    }

    @Override
    public void spegni() {
        System.out.printf("Ventilatore in %s spento.%n", posizione); // Fan in [position] off.
    }
}
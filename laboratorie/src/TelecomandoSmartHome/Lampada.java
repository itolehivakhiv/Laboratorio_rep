package TelecomandoSmartHome;

public class Lampada implements Accendibile {
    private String stanza;

    public Lampada(String stanza) {
        this.stanza = stanza; // room
    }

    @Override
    public void accendi() {
        System.out.printf("Lampada in %s accesa.%n", stanza); // Lamp in [room] on.
    }

    @Override
    public void spegni() {
        System.out.printf("Lampada in %s spenta.%n", stanza); // Lamp in [room] off.
    }
}
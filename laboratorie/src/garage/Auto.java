package garage;

public class Auto extends Veicolo {
    private int porte;

    public Auto(String marca, int porte) {
        super(marca); // must be first line
        this.porte = porte; // doors
    }

    @Override
    public void descrivi() {
        System.out.printf("Auto %s con %d porte%n", marca, porte); // Car [brand] with [doors] doors
    }
}
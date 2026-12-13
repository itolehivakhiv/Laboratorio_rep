public class Cane { // Dog
    private String nome;
    private int eta;

    public Cane(String nome, int eta) {
        this.nome = nome;
        setEta(eta); // validation
    }

    public String getNome() {
        return nome;
    }

    public int getEta() {
        return eta;
    }

    public void setEta(int eta) {
        if (eta >= 0) {
            this.eta = eta;
        } else {
            System.out.printf("Età non valida!%n"); // Invalid age!
        }
    }
    public void abbaia() {
        System.out.printf("%s dice: Bau! Ho %d anni.%n", nome, eta); // [name] says: Woof! I am [age] years old.
    }

    public static void main(String[] args) {
        Cane c1 = new Cane("Fido", 3);
        Cane c2 = new Cane("Rex", 5);
        c1.abbaia();
        c2.abbaia();
    }
}

public class ContaPositivi { // CountPositives

    public static void main(String[] args) {
        int[] numeri = {4, -2, 10, -5, 7, 0};
        int contatore = 0; // counter


        for (int n : numeri) {
            if (n > 0) {
                contatore++;
            }
        }

        System.out.printf("Numeri positivi trovati: %d%n", contatore); // Positive numbers found: [total]
    }
}

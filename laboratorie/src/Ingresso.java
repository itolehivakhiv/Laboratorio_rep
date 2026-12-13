import java.util.Scanner;

public class Ingresso { // Entry / Entrance
    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        cin.useLocale(java.util.Locale.US);

        System.out.printf("Inserisci il tuo nome: "); // Enter your name
        String nome = cin.nextLine();

        System.out.printf("Inserisci la tua età: "); // Enter your age
        int eta = cin.nextInt();

        if (eta >= 18) {
            System.out.printf("Benvenuto %s, puoi entrare!%n", nome); // Welcome [name], you can enter!
        } else {
            System.out.printf("Mi dispiace %s, devi avere almeno 18 anni.%n", nome); // Sorry [name], you must be at least 18
        }

        cin.close();
    }
}
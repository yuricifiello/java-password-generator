import java.util.Scanner;

public class PasswordGenerator {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

        System.out.print("Inserisci il tuo nome: ");
        String nome = input.nextLine();

        System.out.print("Inserisci il tuo cognome: ");
        String cognome = input.nextLine();

        System.out.print("Inserisci il tuo colore preferito: ");
        String colorePreferito = input.nextLine();

        System.out.print("Inserisci il giorno di nascita (numero): ");
        int giorno = input.nextInt();

        System.out.print("Inserisci il mese di nascita (numero): ");
        int mese = input.nextInt();

        System.out.print("Inserisci l'anno di nascita (numero): ");
        int anno = input.nextInt();

        // Calcolo somma
        int somma = giorno + mese + anno;

        // Generazione password
        String password = nome + "-" + cognome + "-" + colorePreferito + "-" + somma;

        // Output
        System.out.println("\nLa tua password è: " + password);

        input.close();

    }
}

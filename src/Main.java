import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Convertisseur de Température ---");
        System.out.print("Entrez la valeur de température : ");
        double value = scanner.nextDouble();
        scanner.nextLine(); // consommer le retour à la ligne

        System.out.print("Entrez l'unité d'origine (C, F ou K) : ");
        String unit = scanner.nextLine().trim().toUpperCase();

        // 🔹 Appel de la logique de conversion
        TemperatureConversion.convert(value, unit);

        scanner.close();
    }
}

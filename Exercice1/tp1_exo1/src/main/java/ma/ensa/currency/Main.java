package ma.ensa.currency;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExchangeRate rate = new ExchangeRate(0.09, 11.11);
        CurrencyConverter converter = new CurrencyConverter(rate);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bienvenue dans le convertisseur de devises !");
        System.out.println("Saisissez le montant en MAD à convertir en EUR (ou tapez 'exit' pour quitter) :");

        if (scanner.hasNextDouble()) {
            double amount = scanner.nextDouble();
            try {
                double result = converter.convertMadToEur(amount);
                System.out.printf("%.2f MAD = %.2f EUR%n", amount, result);
            } catch (IllegalArgumentException e) {
                System.err.println("Erreur : " + e.getMessage());
            }
        } else {
            System.out.println("Saisie invalide.");
        }
        scanner.close();
    }
}
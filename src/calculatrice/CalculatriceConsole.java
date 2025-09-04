package calculatrice;

import java.util.Scanner;

public class CalculatriceConsole {

    public static void calculer() {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        while (continuer) {
            System.out.println("=== CALCULATRICE JAVA ===");

            double a = lireNombre(scanner, "Entrez le premier nombre : ");
            double b = lireNombre(scanner, "Entrez le deuxième nombre : ");
            char operateur = lireOperateur(scanner);

            double resultat = effectuerCalcul(a, b, operateur);
            System.out.println("Résultat : " + resultat);

            continuer = demanderRecommencer(scanner);
        }

        System.out.println("Merci d'avoir utilisé la calculatrice !");
        scanner.close();
    }

    public static double lireNombre(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Entrée invalide. Veuillez entrer un nombre.");
            }
        }
    }

    public static char lireOperateur(Scanner scanner) {
        while (true) {
            System.out.print("Choisissez une opération (+, -, *, /) : ");
            String input = scanner.nextLine();
            if (input.length() == 1 && "+-*/".contains(input)) {
                return input.charAt(0);
            } else {
                System.out.println(" Opération invalide. Essayez encore.");
            }
        }
    }

    public static double effectuerCalcul(double a, double b, char op) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0) {
                    System.out.println(" Division par zéro impossible.");
                    return Double.NaN;
                }
                return a / b;
            default:
                System.out.println(" Opérateur inconnu.");
                return Double.NaN;
        }
    }

    public static boolean demanderRecommencer(Scanner scanner) {
        System.out.print("Voulez-vous faire un autre calcul ? (o/n) : ");
        String reponse = scanner.nextLine().toLowerCase();
        return reponse.equals("o");
    }
}
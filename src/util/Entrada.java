package util;

import java.util.Scanner;

public class Entrada {

    private static final Scanner scanner = new Scanner(System.in);

    public static int lerInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String linha = scanner.nextLine().trim();
                return Integer.parseInt(linha);
            } catch (NumberFormatException e) {
                System.out.println("  Valor inválido. Digite um número inteiro.");
            }
        }
    }

    public static double lerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String linha = scanner.nextLine().trim();
                if (linha.isEmpty()) return 0;
                return Double.parseDouble(linha.replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("  Valor inválido. Digite um número.");
            }
        }
    }

    public static String lerString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }
}

package util;

public class Impressao {

    public static void cabecalho(String titulo) {
        System.out.println("\n" + titulo);
        System.out.println("-".repeat(titulo.length()));
    }

    public static void separador() {
        System.out.println();
    }
}

package main;

import service.GameService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Jogo de Tabuleiro - ULBRA / Estrutura de Dados");
        GameService game = new GameService();
        game.menuPrincipal();
    }
}

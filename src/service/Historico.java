package service;

import estrutura.Fila;

/**
 * Histórico de rodadas implementado sobre a Fila manual com capacidade máxima.
 * Quando a capacidade é atingida, o registro mais antigo é descartado automaticamente.
 */
public class Historico {

    private Fila<String> fila;

    public Historico(int capacidade) {
        fila = new Fila<>(capacidade);
    }

    public void registrar(String entrada) {
        fila.enfileirar(entrada);
    }

    public void exibir() {
        Object[] registros = fila.toArray();
        if (registros.length == 0) {
            System.out.println("  (Histórico vazio)");
            return;
        }
        for (int i = 0; i < registros.length; i++) {
            System.out.println("  " + (i + 1) + ". " + registros[i]);
        }
    }

    public int getTamanho() { return fila.getTamanho(); }
}

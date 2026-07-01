package estrutura;

import model.Jogador;

/*
 * Fila da Prisão — fila própria para controlar a ordem de saída da prisão.
 * Implementada com lista encadeada simples para permitir remoção de jogador específico.
 * Proibido: Queue, ArrayDeque
 */
public class FilaPrisao {

    private static class No {
        Jogador jogador;
        No proximo;

        No(Jogador jogador) {
            this.jogador = jogador;
            this.proximo = null;
        }
    }

    private No inicio;
    private No fim;
    private int tamanho;

    public FilaPrisao() {
        inicio = null;
        fim = null;
        tamanho = 0;
    }

    public void enfileirar(Jogador jogador) {
        No novo = new No(jogador);
        if (fim == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.proximo = novo;
            fim = novo;
        }
        tamanho++;
    }

    public Jogador desenfileirar() {
        if (isEmpty()) throw new RuntimeException("Fila da prisão vazia");
        Jogador jogador = inicio.jogador;
        inicio = inicio.proximo;
        if (inicio == null) fim = null;
        tamanho--;
        return jogador;
    }

    public void remover(Jogador jogador) {
        if (isEmpty()) return;
        if (inicio.jogador == jogador) {
            desenfileirar();
            return;
        }
        No anterior = inicio;
        No cursor = inicio.proximo;
        while (cursor != null) {
            if (cursor.jogador == jogador) {
                anterior.proximo = cursor.proximo;
                if (cursor == fim) fim = anterior;
                tamanho--;
                return;
            }
            anterior = cursor;
            cursor = cursor.proximo;
        }
    }

    public boolean contem(Jogador jogador) {
        No cursor = inicio;
        while (cursor != null) {
            if (cursor.jogador == jogador) return true;
            cursor = cursor.proximo;
        }
        return false;
    }

    public boolean isEmpty() { return tamanho == 0; }
    public int getTamanho() { return tamanho; }

    public Jogador frente() {
        if (isEmpty()) throw new RuntimeException("Fila da prisão vazia");
        return inicio.jogador;
    }
}

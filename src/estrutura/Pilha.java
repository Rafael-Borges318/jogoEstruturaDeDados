package estrutura;

/*
 * Pilha — implementação manual genérica com array dinâmico.
 * Operações: push(), pop(), peek(), isEmpty()
 * Proibido: java.util.Stack
 */
public class Pilha<T> {

    private Object[] dados;
    private int topo;
    private static final int CAPACIDADE_INICIAL = 16;

    public Pilha() {
        dados = new Object[CAPACIDADE_INICIAL];
        topo = -1;
    }

    public void push(T elemento) {
        if (topo == dados.length - 1) {
            expandir();
        }
        dados[++topo] = elemento;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) throw new RuntimeException("Pilha vazia");
        T elemento = (T) dados[topo];
        dados[topo--] = null;
        return elemento;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new RuntimeException("Pilha vazia");
        return (T) dados[topo];
    }

    public boolean isEmpty() {
        return topo == -1;
    }

    public int tamanho() {
        return topo + 1;
    }

    private void expandir() {
        Object[] novo = new Object[dados.length * 2];
        System.arraycopy(dados, 0, novo, 0, dados.length);
        dados = novo;
    }
}

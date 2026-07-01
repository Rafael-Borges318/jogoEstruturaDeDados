package estrutura;

/*
 * Fila — implementação manual genérica com capacidade máxima configurável.
 * Ao atingir a capacidade, o item mais antigo é descartado automaticamente.
 * Proibido: Queue, ArrayDeque
 */
public class Fila<T> {

    private Object[] dados;
    private int inicio;
    private int fim;
    private int tamanho;
    private final int capacidade;

    public Fila(int capacidade) {
        this.capacidade = capacidade;
        dados = new Object[capacidade];
        inicio = 0;
        fim = 0;
        tamanho = 0;
    }

    public void enfileirar(T elemento) {
        if (tamanho == capacidade) {
            inicio = (inicio + 1) % capacidade;
            tamanho--;
        }
        dados[fim] = elemento;
        fim = (fim + 1) % capacidade;
        tamanho++;
    }

    @SuppressWarnings("unchecked")
    public T desenfileirar() {
        if (isEmpty()) throw new RuntimeException("Fila vazia");
        T elemento = (T) dados[inicio];
        dados[inicio] = null;
        inicio = (inicio + 1) % capacidade;
        tamanho--;
        return elemento;
    }

    @SuppressWarnings("unchecked")
    public T frente() {
        if (isEmpty()) throw new RuntimeException("Fila vazia");
        return (T) dados[inicio];
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }

    public int getTamanho() { return tamanho; }
    public int getCapacidade() { return capacidade; }

    @SuppressWarnings("unchecked")
    public T[] toArray() {
        Object[] resultado = new Object[tamanho];
        for (int i = 0; i < tamanho; i++) {
            resultado[i] = dados[(inicio + i) % capacidade];
        }
        return (T[]) resultado;
    }
}

package estrutura;

import model.Casa;

/*
 * Lista Duplamente Ligada Circular — implementação manual.
 * Estrutura: head <-> n1 <-> n2 <-> ... <-> nN <-> (volta para head)
 * Movimentação para frente usa next; retrocesso usa prev.
 * Proibido: java.util.LinkedList
 */
public class ListaDuplamenteLigadaCircular {

    private CasaNode head;
    private int tamanho;

    public ListaDuplamenteLigadaCircular() {
        head = null;
        tamanho = 0;
    }

    public void inserir(Casa casa) {
        CasaNode novo = new CasaNode(casa);
        if (head == null) {
            head = novo;
            head.next = head;
            head.prev = head;
        } else {
            CasaNode last = head.prev;
            last.next = novo;
            novo.prev = last;
            novo.next = head;
            head.prev = novo;
        }
        tamanho++;
    }

    public CasaNode avancar(CasaNode atual, int passos) {
        CasaNode cursor = atual;
        for (int i = 0; i < passos; i++) {
            cursor = cursor.next;
        }
        return cursor;
    }

    public CasaNode retroceder(CasaNode atual, int passos) {
        CasaNode cursor = atual;
        for (int i = 0; i < passos; i++) {
            cursor = cursor.prev;
        }
        return cursor;
    }

    public CasaNode getNoPorIndice(int indice) {
        if (head == null || indice < 0 || indice >= tamanho) return null;
        CasaNode cursor = head;
        for (int i = 0; i < indice; i++) {
            cursor = cursor.next;
        }
        return cursor;
    }

    public int getIndiceDe(CasaNode no) {
        CasaNode cursor = head;
        for (int i = 0; i < tamanho; i++) {
            if (cursor == no) return i;
            cursor = cursor.next;
        }
        return -1;
    }

    public CasaNode getHead() { return head; }
    public int getTamanho() { return tamanho; }
}

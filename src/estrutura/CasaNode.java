package estrutura;

import model.Casa;

public class CasaNode {
    public Casa casa;
    public CasaNode next;
    public CasaNode prev;

    public CasaNode(Casa casa) {
        this.casa = casa;
        this.next = null;
        this.prev = null;
    }
}

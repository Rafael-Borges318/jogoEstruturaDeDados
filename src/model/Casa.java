package model;

public class Casa {

    private String nome;
    private TipoCasa tipo;
    private Imovel imovel; // só preenchido se tipo == IMOVEL

    public Casa(String nome, TipoCasa tipo) {
        this.nome = nome;
        this.tipo = tipo;
        this.imovel = null;
    }

    public Casa(String nome, TipoCasa tipo, Imovel imovel) {
        this.nome = nome;
        this.tipo = tipo;
        this.imovel = imovel;
    }

    public String getNome() { return nome; }
    public TipoCasa getTipo() { return tipo; }
    public Imovel getImovel() { return imovel; }
    public void setImovel(Imovel imovel) { this.imovel = imovel; }

    @Override
    public String toString() {
        return "[" + tipo + "] " + nome;
    }
}

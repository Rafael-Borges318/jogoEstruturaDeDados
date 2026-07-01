package model;

public class Carta {

    private String descricao;
    private TipoCarta tipoCarta;
    private AcaoCarta acao;
    private double valor;   // dinheiro ou número de casas conforme a ação
    private int casas;      // para ações de mover

    public Carta(String descricao, TipoCarta tipoCarta, AcaoCarta acao, double valor, int casas) {
        this.descricao = descricao;
        this.tipoCarta = tipoCarta;
        this.acao = acao;
        this.valor = valor;
        this.casas = casas;
    }

    public String getDescricao() { return descricao; }
    public TipoCarta getTipoCarta() { return tipoCarta; }
    public AcaoCarta getAcao() { return acao; }
    public double getValor() { return valor; }
    public int getCasas() { return casas; }

    @Override
    public String toString() {
        return "[" + tipoCarta + "] " + descricao;
    }
}

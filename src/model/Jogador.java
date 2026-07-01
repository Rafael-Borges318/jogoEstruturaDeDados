package model;

import java.util.ArrayList;
import java.util.List;

public class Jogador {

    private String nome;
    private double saldo;
    private int posicaoAtual;
    private List<Imovel> propriedades;
    private TipoJogador tipo;
    private int voltasCompletas;
    private boolean preso;
    private int tentativasSaidaPrisao;
    private boolean usouSaidaGratuitaPrisao; // exclusivo do Advogado

    public Jogador(String nome, TipoJogador tipo, double saldoInicial) {
        this.nome = nome;
        this.tipo = tipo;
        this.saldo = saldoInicial;
        this.posicaoAtual = 0;
        this.propriedades = new ArrayList<>();
        this.voltasCompletas = 0;
        this.preso = false;
        this.tentativasSaidaPrisao = 0;
        this.usouSaidaGratuitaPrisao = false;
    }

    public double calcularPatrimonio() {
        double total = saldo;
        for (Imovel im : propriedades) {
            total += im.getValorCompra();
        }
        return total;
    }

    public void adicionarPropriedade(Imovel imovel) {
        propriedades.add(imovel);
        imovel.setProprietario(this);
    }

    public void removerPropriedade(Imovel imovel) {
        propriedades.remove(imovel);
        imovel.setProprietario(null);
    }

    public boolean estaFalido() {
        return saldo < 0 && propriedades.isEmpty();
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public void adicionarSaldo(double valor) { this.saldo += valor; }
    public void subtrairSaldo(double valor) { this.saldo -= valor; }

    public int getPosicaoAtual() { return posicaoAtual; }
    public void setPosicaoAtual(int posicaoAtual) { this.posicaoAtual = posicaoAtual; }

    public List<Imovel> getPropriedades() { return propriedades; }

    public TipoJogador getTipo() { return tipo; }
    public void setTipo(TipoJogador tipo) { this.tipo = tipo; }

    public int getVoltasCompletas() { return voltasCompletas; }
    public void incrementarVoltas() { this.voltasCompletas++; }

    public boolean isPreso() { return preso; }
    public void setPreso(boolean preso) {
        this.preso = preso;
        if (preso) {
            this.tentativasSaidaPrisao = 0;
        }
    }

    public int getTentativasSaidaPrisao() { return tentativasSaidaPrisao; }
    public void incrementarTentativas() { this.tentativasSaidaPrisao++; }

    public boolean isUsouSaidaGratuitaPrisao() { return usouSaidaGratuitaPrisao; }
    public void setUsouSaidaGratuitaPrisao(boolean usado) { this.usouSaidaGratuitaPrisao = usado; }

    @Override
    public String toString() {
        return String.format("%s (%s) | Saldo: R$%.2f | Patrimônio: R$%.2f | Voltas: %d | Preso: %s",
                nome, tipo, saldo, calcularPatrimonio(), voltasCompletas, preso ? "Sim" : "Não");
    }
}

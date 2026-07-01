package service;

import estrutura.FilaPrisao;
import model.Jogador;
import model.TipoJogador;

public class PrisaoManager {

    private FilaPrisao filaPrisao;
    private double valorFianca;

    public PrisaoManager(double valorFianca) {
        this.filaPrisao = new FilaPrisao();
        this.valorFianca = valorFianca;
    }

    public void prender(Jogador jogador) {
        if (!jogador.isPreso()) {
            jogador.setPreso(true);
            filaPrisao.enfileirar(jogador);
            System.out.println(jogador.getNome() + " foi preso!");
        }
    }

    public boolean tentarSair(Jogador jogador, int dado1, int dado2, int opcao) {
        if (!jogador.isPreso()) return true;

        jogador.incrementarTentativas();
        int tentativas = jogador.getTentativasSaidaPrisao();

        if (opcao == 3 && jogador.getTipo() == TipoJogador.ADVOGADO
                && !jogador.isUsouSaidaGratuitaPrisao()) {
            jogador.setUsouSaidaGratuitaPrisao(true);
            libertar(jogador);
            System.out.println(jogador.getNome() + " usou a saída gratuita do Advogado.");
            return true;
        }

        if (opcao == 1) {
            if (jogador.getSaldo() >= valorFianca) {
                jogador.subtrairSaldo(valorFianca);
                libertar(jogador);
                System.out.printf("%s pagou a fiança de R$%.2f e foi liberado.%n",
                        jogador.getNome(), valorFianca);
                return true;
            } else {
                System.out.println("Saldo insuficiente para pagar a fiança.");
            }
        }

        if (dado1 == dado2) {
            libertar(jogador);
            System.out.printf("%s tirou dados iguais (%d,%d) e foi liberado.%n",
                    jogador.getNome(), dado1, dado2);
            return true;
        }

        if (tentativas >= 3) {
            libertar(jogador);
            System.out.println(jogador.getNome() + " atingiu 3 tentativas e saiu automaticamente da prisão.");
            return true;
        }

        System.out.printf("%s permanece preso (tentativa %d/3).%n", jogador.getNome(), tentativas);
        return false;
    }

    private void libertar(Jogador jogador) {
        jogador.setPreso(false);
        filaPrisao.remover(jogador);
    }

    public FilaPrisao getFilaPrisao() { return filaPrisao; }
    public double getValorFianca() { return valorFianca; }
}

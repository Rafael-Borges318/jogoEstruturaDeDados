package service;

import estrutura.Pilha;
import model.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Baralho {

    private Pilha<Carta> pilha;
    private List<Carta> todasCartas;

    public Baralho() {
        todasCartas = criarCartas();
        pilha = new Pilha<>();
        embaralharEReconstruir();
    }

    public Carta comprar() {
        if (pilha.isEmpty()) {
            embaralharEReconstruir();
        }
        return pilha.pop();
    }

    private void embaralharEReconstruir() {
        List<Carta> lista = new ArrayList<>(todasCartas);
        Collections.shuffle(lista);
        pilha = new Pilha<>();
        for (int i = lista.size() - 1; i >= 0; i--) {
            pilha.push(lista.get(i));
        }
    }

    private List<Carta> criarCartas() {
        List<Carta> cartas = new ArrayList<>();

        cartas.add(new Carta("Você recebeu dividendos! Ganhe R$200.",
                TipoCarta.POSITIVA, AcaoCarta.RECEBER_DINHEIRO, 200, 0));
        cartas.add(new Carta("Prêmio de loteria! Ganhe R$500.",
                TipoCarta.POSITIVA, AcaoCarta.RECEBER_DINHEIRO, 500, 0));
        cartas.add(new Carta("Vento favorável! Avance 3 casas.",
                TipoCarta.POSITIVA, AcaoCarta.AVANCAR_CASAS, 0, 3));
        cartas.add(new Carta("Atalho descoberto! Avance 5 casas.",
                TipoCarta.POSITIVA, AcaoCarta.AVANCAR_CASAS, 0, 5));
        cartas.add(new Carta("Vá para o INÍCIO e receba seu salário.",
                TipoCarta.POSITIVA, AcaoCarta.IR_PARA_INICIO, 0, 0));
        cartas.add(new Carta("Cada jogador te paga R$100 de presente!",
                TipoCarta.POSITIVA, AcaoCarta.RECEBER_DE_JOGADORES, 100, 0));
        cartas.add(new Carta("Bônus de produtividade! Receba R$300.",
                TipoCarta.POSITIVA, AcaoCarta.RECEBER_DINHEIRO, 300, 0));

        cartas.add(new Carta("Multa de trânsito! Pague R$150.",
                TipoCarta.NEGATIVA, AcaoCarta.PAGAR_DINHEIRO, 150, 0));
        cartas.add(new Carta("Conserto do carro! Pague R$250.",
                TipoCarta.NEGATIVA, AcaoCarta.PAGAR_DINHEIRO, 250, 0));
        cartas.add(new Carta("Engarrafamento! Volte 3 casas.",
                TipoCarta.NEGATIVA, AcaoCarta.VOLTAR_CASAS, 0, 3));
        cartas.add(new Carta("Desvio obrigatório! Volte 5 casas.",
                TipoCarta.NEGATIVA, AcaoCarta.VOLTAR_CASAS, 0, 5));
        cartas.add(new Carta("Preso por suspeita! Vá para a prisão.",
                TipoCarta.NEGATIVA, AcaoCarta.IR_PARA_PRISAO, 0, 0));
        cartas.add(new Carta("Rodada de presentes forçada! Pague R$100 a cada jogador.",
                TipoCarta.NEGATIVA, AcaoCarta.PAGAR_A_JOGADORES, 100, 0));
        cartas.add(new Carta("Acidente doméstico! Pague R$400.",
                TipoCarta.NEGATIVA, AcaoCarta.PAGAR_DINHEIRO, 400, 0));

        return cartas;
    }
}

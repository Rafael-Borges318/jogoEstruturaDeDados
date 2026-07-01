package service;

import estrutura.CasaNode;
import estrutura.ListaDuplamenteLigadaCircular;
import model.*;

import java.util.List;

public class Tabuleiro {

    private ListaDuplamenteLigadaCircular lista;
    private CasaNode casaPrisao;

    public Tabuleiro() {
        lista = new ListaDuplamenteLigadaCircular();
    }

    public void construir(List<Imovel> imoveis) {
        lista = new ListaDuplamenteLigadaCircular();
        lista.inserir(new Casa("INÍCIO", TipoCasa.INICIO));

        int totalImoveis = imoveis.size();
        int indiceImovel = 0;

        TipoCasa[] especiais = {
            TipoCasa.IMPOSTO, TipoCasa.SORTE_REVES, TipoCasa.LEILAO,
            TipoCasa.RESTITUICAO, TipoCasa.SORTE_REVES, TipoCasa.PRISAO,
            TipoCasa.IMPOSTO, TipoCasa.SORTE_REVES, TipoCasa.LEILAO,
            TipoCasa.RESTITUICAO
        };
        String[] nomesEspeciais = {
            "IMPOSTO", "SORTE/REVÉS", "LEILÃO",
            "RESTITUIÇÃO", "SORTE/REVÉS", "PRISÃO",
            "IMPOSTO", "SORTE/REVÉS", "LEILÃO",
            "RESTITUIÇÃO"
        };

        int imovelPorBloco = Math.max(1, totalImoveis / especiais.length);

        for (int bloco = 0; bloco < especiais.length && indiceImovel < totalImoveis; bloco++) {
            int fim = Math.min(indiceImovel + imovelPorBloco, totalImoveis);
            while (indiceImovel < fim) {
                Imovel im = imoveis.get(indiceImovel++);
                lista.inserir(new Casa(im.getNome(), TipoCasa.IMOVEL, im));
            }
            Casa casaEspecial = new Casa(nomesEspeciais[bloco], especiais[bloco]);
            lista.inserir(casaEspecial);
            if (especiais[bloco] == TipoCasa.PRISAO) {
                casaPrisao = lista.getHead().prev;
            }
        }

        while (indiceImovel < totalImoveis) {
            Imovel im = imoveis.get(indiceImovel++);
            lista.inserir(new Casa(im.getNome(), TipoCasa.IMOVEL, im));
        }

        if (casaPrisao == null) {
            casaPrisao = encontrarPrimeiraCasa(TipoCasa.PRISAO);
        }
    }

    private CasaNode encontrarPrimeiraCasa(TipoCasa tipo) {
        CasaNode cursor = lista.getHead();
        for (int i = 0; i < lista.getTamanho(); i++) {
            if (cursor.casa.getTipo() == tipo) return cursor;
            cursor = cursor.next;
        }
        return null;
    }

    // Avança usando next; o callback é disparado ao cruzar o INÍCIO
    public CasaNode avancar(CasaNode atual, int passos, Runnable aoPassarPeloInicio) {
        CasaNode cursor = atual;
        for (int i = 0; i < passos; i++) {
            cursor = cursor.next;
            if (cursor == lista.getHead() && aoPassarPeloInicio != null) {
                aoPassarPeloInicio.run();
            }
        }
        return cursor;
    }

    // Retrocede usando prev — cartas de retrocesso obrigatoriamente usam este método
    public CasaNode retroceder(CasaNode atual, int passos) {
        return lista.retroceder(atual, passos);
    }

    public CasaNode getCasaPrisaoNode() { return casaPrisao; }
    public CasaNode getHead() { return lista.getHead(); }
    public int getTamanho() { return lista.getTamanho(); }
    public ListaDuplamenteLigadaCircular getLista() { return lista; }

    public int getIndiceDe(CasaNode no) {
        return lista.getIndiceDe(no);
    }

    public void exibir() {
        System.out.println("Tabuleiro (" + lista.getTamanho() + " casas):");
        CasaNode cursor = lista.getHead();
        for (int i = 0; i < lista.getTamanho(); i++) {
            System.out.printf("  [%2d] %s%n", i, cursor.casa);
            cursor = cursor.next;
        }
    }
}

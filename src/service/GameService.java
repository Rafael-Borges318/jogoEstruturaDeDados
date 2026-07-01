package service;

import estrutura.CasaNode;
import model.*;
import util.Entrada;
import util.Impressao;

import java.util.*;

public class GameService {

    private double saldoInicial;
    private double salario;
    private int maxRodadas;
    private double valorFianca;
    private int tamanhoHistorico;

    private List<Jogador> jogadores;
    private List<Imovel> imoveis;
    private Tabuleiro tabuleiro;
    private Baralho baralho;
    private Historico historico;
    private PrisaoManager prisaoManager;
    private Map<Jogador, CasaNode> posicoes;

    private Random random = new Random();
    private int rodadaAtual = 0;

    public GameService() {
        jogadores = new ArrayList<>();
        imoveis = new ArrayList<>();
        posicoes = new HashMap<>();
    }

    public void menuPrincipal() {
        boolean rodando = true;
        while (rodando) {
            Impressao.cabecalho("Menu Principal");
            System.out.println("1. Gerenciar Imoveis");
            System.out.println("2. Gerenciar Jogadores");
            System.out.println("3. Configuracoes da Partida");
            System.out.println("4. Iniciar Partida");
            System.out.println("0. Sair");
            int op = Entrada.lerInt("Opcao: ");
            switch (op) {
                case 1 -> menuImoveis();
                case 2 -> menuJogadores();
                case 3 -> menuConfiguracoes();
                case 4 -> {
                    if (validarParaIniciar()) {
                        iniciarPartida();
                        rodando = false;
                    }
                }
                case 0 -> rodando = false;
                default -> System.out.println("Opcao invalida.");
            }
        }
    }

    private void menuImoveis() {
        boolean loop = true;
        while (loop) {
            Impressao.cabecalho("Imoveis (" + imoveis.size() + "/40)");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Atualizar");
            System.out.println("4. Remover");
            System.out.println("0. Voltar");
            int op = Entrada.lerInt("Opcao: ");
            switch (op) {
                case 1 -> cadastrarImovel();
                case 2 -> listarImoveis();
                case 3 -> atualizarImovel();
                case 4 -> removerImovel();
                case 0 -> loop = false;
                default -> System.out.println("Opcao invalida.");
            }
        }
    }

    private void cadastrarImovel() {
        if (imoveis.size() >= 40) {
            System.out.println("Limite de 40 imoveis atingido.");
            return;
        }
        String nome = Entrada.lerString("Nome do imovel: ");
        double valor = Entrada.lerDouble("Valor de compra: R$");
        double aluguel = Entrada.lerDouble("Aluguel base: R$");
        imoveis.add(new Imovel(nome, valor, aluguel));
        System.out.println("Imovel '" + nome + "' cadastrado.");
    }

    private void listarImoveis() {
        if (imoveis.isEmpty()) {
            System.out.println("Nenhum imovel cadastrado.");
            return;
        }
        for (int i = 0; i < imoveis.size(); i++) {
            System.out.println((i + 1) + ". " + imoveis.get(i));
        }
    }

    private void atualizarImovel() {
        listarImoveis();
        if (imoveis.isEmpty()) return;
        int idx = Entrada.lerInt("Numero do imovel (0 = cancelar): ") - 1;
        if (idx < 0 || idx >= imoveis.size()) return;
        Imovel im = imoveis.get(idx);
        String nome = Entrada.lerString("Novo nome (" + im.getNome() + "): ");
        if (!nome.isBlank()) im.setNome(nome);
        double valor = Entrada.lerDouble("Novo valor de compra (0 = manter): ");
        if (valor > 0) im.setValorCompra(valor);
        double aluguel = Entrada.lerDouble("Novo aluguel base (0 = manter): ");
        if (aluguel > 0) im.setAluguelBase(aluguel);
        System.out.println("Imovel atualizado.");
    }

    private void removerImovel() {
        listarImoveis();
        if (imoveis.isEmpty()) return;
        int idx = Entrada.lerInt("Numero do imovel a remover (0 = cancelar): ") - 1;
        if (idx < 0 || idx >= imoveis.size()) return;
        System.out.println("Imovel '" + imoveis.remove(idx).getNome() + "' removido.");
    }

    private void menuJogadores() {
        boolean loop = true;
        while (loop) {
            Impressao.cabecalho("Jogadores (" + jogadores.size() + "/6)");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar");
            System.out.println("3. Atualizar");
            System.out.println("4. Remover");
            System.out.println("0. Voltar");
            int op = Entrada.lerInt("Opcao: ");
            switch (op) {
                case 1 -> cadastrarJogador();
                case 2 -> listarJogadores();
                case 3 -> atualizarJogador();
                case 4 -> removerJogador();
                case 0 -> loop = false;
                default -> System.out.println("Opcao invalida.");
            }
        }
    }

    private void cadastrarJogador() {
        if (jogadores.size() >= 6) {
            System.out.println("Limite de 6 jogadores atingido.");
            return;
        }
        String nome = Entrada.lerString("Nome: ");
        TipoJogador tipo = escolherTipoJogador();
        double saldo = (saldoInicial > 0) ? saldoInicial : 1500.0;
        jogadores.add(new Jogador(nome, tipo, saldo));
        System.out.println("Jogador '" + nome + "' (" + tipo + ") cadastrado.");
    }

    private TipoJogador escolherTipoJogador() {
        System.out.println("Tipo de personagem:");
        System.out.println("  1. ESPECULADOR  - +20% salario, +10% imposto");
        System.out.println("  2. NEGOCIANTE   - paga 10% menos de aluguel");
        System.out.println("  3. ADVOGADO     - sai da prisao gratis uma vez");
        System.out.println("  4. CONSTRUTOR   - imoveis com +15% aluguel");
        int op = Entrada.lerInt("Tipo: ");
        return switch (op) {
            case 2 -> TipoJogador.NEGOCIANTE;
            case 3 -> TipoJogador.ADVOGADO;
            case 4 -> TipoJogador.CONSTRUTOR;
            default -> TipoJogador.ESPECULADOR;
        };
    }

    private void listarJogadores() {
        if (jogadores.isEmpty()) {
            System.out.println("Nenhum jogador cadastrado.");
            return;
        }
        for (int i = 0; i < jogadores.size(); i++) {
            System.out.println((i + 1) + ". " + jogadores.get(i));
        }
    }

    private void atualizarJogador() {
        listarJogadores();
        if (jogadores.isEmpty()) return;
        int idx = Entrada.lerInt("Numero do jogador (0 = cancelar): ") - 1;
        if (idx < 0 || idx >= jogadores.size()) return;
        Jogador j = jogadores.get(idx);
        String nome = Entrada.lerString("Novo nome (" + j.getNome() + "): ");
        if (!nome.isBlank()) j.setNome(nome);
        if (Entrada.lerString("Alterar tipo? (s/n): ").equalsIgnoreCase("s")) {
            j.setTipo(escolherTipoJogador());
        }
        System.out.println("Jogador atualizado.");
    }

    private void removerJogador() {
        listarJogadores();
        if (jogadores.isEmpty()) return;
        int idx = Entrada.lerInt("Numero do jogador a remover (0 = cancelar): ") - 1;
        if (idx < 0 || idx >= jogadores.size()) return;
        System.out.println("Jogador '" + jogadores.remove(idx).getNome() + "' removido.");
    }

    private void menuConfiguracoes() {
        Impressao.cabecalho("Configuracoes da Partida");
        saldoInicial = Entrada.lerDouble("Saldo inicial por jogador (padrao 1500): ");
        if (saldoInicial <= 0) saldoInicial = 1500;
        salario = Entrada.lerDouble("Salario ao passar pelo INICIO (padrao 200): ");
        if (salario <= 0) salario = 200;
        maxRodadas = Entrada.lerInt("Maximo de rodadas (padrao 50): ");
        if (maxRodadas <= 0) maxRodadas = 50;
        valorFianca = Entrada.lerDouble("Valor da fianca (padrao 150): ");
        if (valorFianca <= 0) valorFianca = 150;
        tamanhoHistorico = Entrada.lerInt("Tamanho maximo do historico (padrao 20): ");
        if (tamanhoHistorico <= 0) tamanhoHistorico = 20;

        for (Jogador j : jogadores) {
            j.setSaldo(saldoInicial);
        }
        System.out.println("Configuracoes salvas.");
    }

    private boolean validarParaIniciar() {
        if (imoveis.size() < 10) {
            System.out.println("Minimo de 10 imoveis necessarios (atual: " + imoveis.size() + ").");
            return false;
        }
        if (jogadores.size() < 2) {
            System.out.println("Minimo de 2 jogadores necessarios (atual: " + jogadores.size() + ").");
            return false;
        }
        if (saldoInicial <= 0) saldoInicial = 1500;
        if (salario <= 0) salario = 200;
        if (maxRodadas <= 0) maxRodadas = 50;
        if (valorFianca <= 0) valorFianca = 150;
        if (tamanhoHistorico <= 0) tamanhoHistorico = 20;
        return true;
    }

    private void iniciarPartida() {
        for (Jogador j : jogadores) {
            j.setSaldo(saldoInicial);
        }

        tabuleiro = new Tabuleiro();
        tabuleiro.construir(imoveis);
        baralho = new Baralho();
        historico = new Historico(tamanhoHistorico);
        prisaoManager = new PrisaoManager(valorFianca);

        for (Jogador j : jogadores) {
            posicoes.put(j, tabuleiro.getHead());
        }

        Impressao.cabecalho("Partida iniciada");
        tabuleiro.exibir();
        System.out.println("\nPressione ENTER para comecar...");
        Entrada.lerString("");

        rodarPartida();
        exibirRelatorioFinal();
    }

    private void rodarPartida() {
        rodadaAtual = 0;
        while (rodadaAtual < maxRodadas && jogadores.size() > 1) {
            rodadaAtual++;
            List<Jogador> turnoAtual = new ArrayList<>(jogadores);
            for (Jogador jogador : turnoAtual) {
                if (!jogadores.contains(jogador)) continue;
                executarTurno(jogador);
                if (jogadores.size() <= 1) break;
            }
        }
    }

    private void executarTurno(Jogador jogador) {
        Impressao.separador();
        System.out.printf("Rodada %d | %s (%s)%n", rodadaAtual, jogador.getNome(), jogador.getTipo());
        System.out.printf("Saldo: R$%.2f | Patrimonio: R$%.2f | Posicao: %s%n",
                jogador.getSaldo(), jogador.calcularPatrimonio(),
                posicoes.get(jogador).casa.getNome());

        if (jogador.isPreso()) {
            executarTurnoPreso(jogador);
            return;
        }

        System.out.println("Pressione ENTER para lancar os dados...");
        Entrada.lerString("");

        int dado1 = rolarDado();
        int dado2 = rolarDado();
        int total = dado1 + dado2;
        System.out.printf("Dados: [%d] + [%d] = %d%n", dado1, dado2, total);

        CasaNode origem = posicoes.get(jogador);
        String nomeOrigem = origem.casa.getNome();
        double saldoAntes = jogador.getSaldo();

        final Jogador jRef = jogador;
        CasaNode destino = tabuleiro.avancar(origem, total, () -> receberSalario(jRef));

        posicoes.put(jogador, destino);
        String nomeDestino = destino.casa.getNome();
        System.out.printf("Moveu: %s -> %s%n", nomeOrigem, nomeDestino);

        aplicarEfeitoCasa(jogador, destino);

        historico.registrar(String.format("R%d | %s | %d+%d | %s->%s | R$%.2f->R$%.2f",
                rodadaAtual, jogador.getNome(), dado1, dado2,
                nomeOrigem, nomeDestino, saldoAntes, jogador.getSaldo()));

        verificarFalencia(jogador);
    }

    private void executarTurnoPreso(Jogador jogador) {
        System.out.println(jogador.getNome() + " esta PRESO (tentativa " + jogador.getTentativasSaidaPrisao() + "/3)");

        boolean podeGratis = jogador.getTipo() == TipoJogador.ADVOGADO
                && !jogador.isUsouSaidaGratuitaPrisao();

        System.out.println("  1. Pagar fianca (R$" + valorFianca + ")");
        System.out.println("  2. Tentar dados iguais");
        if (podeGratis) System.out.println("  3. Saida gratuita (Advogado)");
        int opcao = Entrada.lerInt("  Escolha: ");

        int dado1 = rolarDado();
        int dado2 = rolarDado();
        System.out.printf("  Dados: [%d] + [%d]%n", dado1, dado2);

        boolean saiu = prisaoManager.tentarSair(jogador, dado1, dado2, opcao);

        if (saiu) {
            CasaNode origem = posicoes.get(jogador);
            final Jogador jRef = jogador;
            CasaNode destino = tabuleiro.avancar(origem, dado1 + dado2, () -> receberSalario(jRef));
            posicoes.put(jogador, destino);
            System.out.printf("  Moveu para: %s%n", destino.casa.getNome());
            aplicarEfeitoCasa(jogador, destino);
        }

        historico.registrar(String.format("R%d | %s | PRESO | tentativa %d",
                rodadaAtual, jogador.getNome(), jogador.getTentativasSaidaPrisao()));
        verificarFalencia(jogador);
    }

    private void aplicarEfeitoCasa(Jogador jogador, CasaNode no) {
        Casa casa = no.casa;
        System.out.println("Casa: " + casa);
        switch (casa.getTipo()) {
            case INICIO      -> {}
            case IMOVEL      -> aplicarEfeitoImovel(jogador, casa.getImovel());
            case IMPOSTO     -> aplicarImposto(jogador);
            case RESTITUICAO -> aplicarRestituicao(jogador);
            case PRISAO      -> prisaoManager.prender(jogador);
            case LEILAO      -> aplicarLeilao();
            case SORTE_REVES -> aplicarCartaSorteReves(jogador);
        }
    }

    private void aplicarEfeitoImovel(Jogador jogador, Imovel imovel) {
        if (imovel == null) return;
        imovel.registrarVisita();

        if (imovel.getProprietario() == null) {
            System.out.printf("Imovel disponivel: %s | Compra: R$%.2f | Aluguel atual: R$%.2f%n",
                    imovel.getNome(), imovel.getValorCompra(), imovel.calcularAluguel());
            System.out.printf("Seu saldo: R$%.2f%n", jogador.getSaldo());
            if (jogador.getSaldo() >= imovel.getValorCompra()) {
                if (Entrada.lerString("Deseja comprar? (s/n): ").equalsIgnoreCase("s")) {
                    jogador.subtrairSaldo(imovel.getValorCompra());
                    jogador.adicionarPropriedade(imovel);
                    System.out.printf("%s comprou %s por R$%.2f.%n",
                            jogador.getNome(), imovel.getNome(), imovel.getValorCompra());
                }
            } else {
                System.out.println("Saldo insuficiente para comprar.");
            }

        } else if (imovel.getProprietario() == jogador) {
            System.out.println("Voce e o dono deste imovel.");

        } else {
            Jogador dono = imovel.getProprietario();
            double aluguel = imovel.calcularAluguel();
            if (jogador.getTipo() == TipoJogador.NEGOCIANTE) {
                aluguel *= 0.90;
            }
            jogador.subtrairSaldo(aluguel);
            dono.adicionarSaldo(aluguel);
            imovel.registrarAluguelCobrado(aluguel);
            System.out.printf("%s pagou R$%.2f de aluguel a %s.%n",
                    jogador.getNome(), aluguel, dono.getNome());
        }
    }

    private void aplicarImposto(Jogador jogador) {
        double patrimonio = jogador.calcularPatrimonio();
        double taxa = (jogador.getTipo() == TipoJogador.ESPECULADOR) ? 0.055 : 0.05;
        double imposto = patrimonio * taxa;
        jogador.subtrairSaldo(imposto);
        System.out.printf("%s pagou R$%.2f de imposto (%.1f%% do patrimonio R$%.2f).%n",
                jogador.getNome(), imposto, taxa * 100, patrimonio);
    }

    private void aplicarRestituicao(Jogador jogador) {
        double valor = salario * 0.10;
        jogador.adicionarSaldo(valor);
        System.out.printf("%s recebeu restituicao de R$%.2f.%n", jogador.getNome(), valor);
    }

    private void aplicarLeilao() {
        List<Imovel> semDono = new ArrayList<>();
        for (Imovel im : imoveis) {
            if (im.getProprietario() == null) semDono.add(im);
        }

        if (semDono.isEmpty()) {
            System.out.println("Nenhum imovel disponivel para leilao.");
            return;
        }

        Imovel imovelLeilao = semDono.get(random.nextInt(semDono.size()));
        double lanceMinimo = imovelLeilao.getValorCompra() * 0.50;

        System.out.printf("Leilao: %s | Valor original: R$%.2f | Lance minimo: R$%.2f%n",
                imovelLeilao.getNome(), imovelLeilao.getValorCompra(), lanceMinimo);

        Jogador vencedor = null;
        double maiorLance = 0;

        for (Jogador j : jogadores) {
            System.out.printf("%s (saldo R$%.2f), seu lance (0 = passar): R$", j.getNome(), j.getSaldo());
            double lance = Entrada.lerDouble("");
            if (lance >= lanceMinimo && lance <= j.getSaldo() && lance > maiorLance) {
                maiorLance = lance;
                vencedor = j;
            } else if (lance > 0) {
                System.out.println("Lance invalido.");
            }
        }

        if (vencedor != null) {
            vencedor.subtrairSaldo(maiorLance);
            vencedor.adicionarPropriedade(imovelLeilao);
            System.out.printf("%s venceu o leilao com R$%.2f e adquiriu %s.%n",
                    vencedor.getNome(), maiorLance, imovelLeilao.getNome());
        } else {
            System.out.println("Nenhum lance valido. Imovel permanece sem dono.");
        }
    }

    private void aplicarCartaSorteReves(Jogador jogador) {
        Carta carta = baralho.comprar();
        System.out.println("Carta: " + carta);

        CasaNode noAtual = posicoes.get(jogador);

        switch (carta.getAcao()) {
            case RECEBER_DINHEIRO -> {
                jogador.adicionarSaldo(carta.getValor());
                System.out.printf("%s recebeu R$%.2f.%n", jogador.getNome(), carta.getValor());
            }
            case PAGAR_DINHEIRO -> {
                jogador.subtrairSaldo(carta.getValor());
                System.out.printf("%s pagou R$%.2f.%n", jogador.getNome(), carta.getValor());
            }
            case AVANCAR_CASAS -> {
                final Jogador jRef = jogador;
                CasaNode destino = tabuleiro.avancar(noAtual, carta.getCasas(), () -> receberSalario(jRef));
                posicoes.put(jogador, destino);
                System.out.printf("%s avancou %d casas para %s.%n",
                        jogador.getNome(), carta.getCasas(), destino.casa.getNome());
                aplicarEfeitoCasa(jogador, destino);
            }
            case VOLTAR_CASAS -> {
                // Retrocesso via prev — nao recebe salario ao cruzar INICIO
                CasaNode destino = tabuleiro.retroceder(noAtual, carta.getCasas());
                posicoes.put(jogador, destino);
                System.out.printf("%s voltou %d casas para %s.%n",
                        jogador.getNome(), carta.getCasas(), destino.casa.getNome());
                aplicarEfeitoCasa(jogador, destino);
            }
            case IR_PARA_INICIO -> {
                posicoes.put(jogador, tabuleiro.getHead());
                receberSalario(jogador);
                System.out.printf("%s foi para o INICIO e recebeu salario.%n", jogador.getNome());
            }
            case IR_PARA_PRISAO -> {
                CasaNode nodePrisao = tabuleiro.getCasaPrisaoNode();
                if (nodePrisao != null) posicoes.put(jogador, nodePrisao);
                prisaoManager.prender(jogador);
            }
            case RECEBER_DE_JOGADORES -> {
                double total = 0;
                for (Jogador outro : jogadores) {
                    if (outro != jogador) {
                        outro.subtrairSaldo(carta.getValor());
                        total += carta.getValor();
                    }
                }
                jogador.adicionarSaldo(total);
                System.out.printf("%s recebeu R$%.2f de cada jogador. Total: R$%.2f%n",
                        jogador.getNome(), carta.getValor(), total);
            }
            case PAGAR_A_JOGADORES -> {
                double totalPago = carta.getValor() * (jogadores.size() - 1);
                jogador.subtrairSaldo(totalPago);
                for (Jogador outro : jogadores) {
                    if (outro != jogador) outro.adicionarSaldo(carta.getValor());
                }
                System.out.printf("%s pagou R$%.2f a cada jogador. Total: R$%.2f%n",
                        jogador.getNome(), carta.getValor(), totalPago);
            }
        }
    }

    private void receberSalario(Jogador jogador) {
        double valor = (jogador.getTipo() == TipoJogador.ESPECULADOR) ? salario * 1.20 : salario;
        jogador.adicionarSaldo(valor);
        jogador.incrementarVoltas();
        System.out.printf("%s passou pelo INICIO e recebeu R$%.2f (volta %d).%n",
                jogador.getNome(), valor, jogador.getVoltasCompletas());
    }

    private void verificarFalencia(Jogador jogador) {
        if (jogador.estaFalido()) {
            System.out.printf("%s esta falido e foi eliminado.%n", jogador.getNome());
            for (Imovel im : new ArrayList<>(jogador.getPropriedades())) {
                jogador.removerPropriedade(im);
            }
            posicoes.remove(jogador);
            jogadores.remove(jogador);
        }
    }

    private int rolarDado() {
        return random.nextInt(6) + 1;
    }

    private void exibirRelatorioFinal() {
        Impressao.cabecalho("Relatorio Final — Rodada " + rodadaAtual);

        List<Jogador> ranking = new ArrayList<>(jogadores);
        ranking.sort((a, b) -> Double.compare(b.calcularPatrimonio(), a.calcularPatrimonio()));

        System.out.println("\nRanking por patrimonio:");
        for (int i = 0; i < ranking.size(); i++) {
            Jogador j = ranking.get(i);
            System.out.printf("  %d. %s | Patrimonio: R$%.2f | Saldo: R$%.2f%n",
                    i + 1, j.getNome(), j.calcularPatrimonio(), j.getSaldo());
        }

        System.out.println("\nVoltas completas:");
        for (Jogador j : ranking) {
            System.out.printf("  %s: %d volta(s)%n", j.getNome(), j.getVoltasCompletas());
        }

        System.out.println("\nImovel com maior aluguel cobrado:");
        Imovel maisFaturou = null;
        for (Imovel im : imoveis) {
            if (maisFaturou == null || im.getTotalAluguelCobrado() > maisFaturou.getTotalAluguelCobrado()) {
                maisFaturou = im;
            }
        }
        if (maisFaturou != null && maisFaturou.getTotalAluguelCobrado() > 0) {
            System.out.printf("  %s | Total cobrado: R$%.2f%n",
                    maisFaturou.getNome(), maisFaturou.getTotalAluguelCobrado());
        } else {
            System.out.println("  Nenhum aluguel cobrado.");
        }

        System.out.println("\nHistorico de rodadas:");
        historico.exibir();

        System.out.println();
        if (jogadores.size() == 1) {
            System.out.println("Vencedor: " + jogadores.get(0).getNome());
        } else if (!jogadores.isEmpty()) {
            System.out.println("Partida encerrada por limite de rodadas.");
            System.out.println("Vencedor: " + ranking.get(0).getNome() + " (maior patrimonio)");
        }
    }
}

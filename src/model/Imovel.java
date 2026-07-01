package model;

public class Imovel {

    private String nome;
    private double valorCompra;
    private double aluguelBase;
    private Jogador proprietario;
    private double multiplicadorDemanda;
    private double totalAluguelCobrado;

    public Imovel(String nome, double valorCompra, double aluguelBase) {
        this.nome = nome;
        this.valorCompra = valorCompra;
        this.aluguelBase = aluguelBase;
        this.proprietario = null;
        this.multiplicadorDemanda = 1.0;
        this.totalAluguelCobrado = 0.0;
    }

    // Calcula o aluguel atual considerando multiplicador de demanda e bônus de construtor
    public double calcularAluguel() {
        double aluguel = aluguelBase * multiplicadorDemanda;
        if (proprietario != null && proprietario.getTipo() == TipoJogador.CONSTRUTOR) {
            aluguel *= 1.15;
        }
        return aluguel;
    }

    // Aumenta o multiplicador de demanda a cada visita (máx 2.0)
    public void registrarVisita() {
        if (multiplicadorDemanda < 2.0) {
            multiplicadorDemanda = Math.min(2.0, multiplicadorDemanda + 0.1);
        }
    }

    public void registrarAluguelCobrado(double valor) {
        totalAluguelCobrado += valor;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getValorCompra() { return valorCompra; }
    public void setValorCompra(double valorCompra) { this.valorCompra = valorCompra; }

    public double getAluguelBase() { return aluguelBase; }
    public void setAluguelBase(double aluguelBase) { this.aluguelBase = aluguelBase; }

    public Jogador getProprietario() { return proprietario; }
    public void setProprietario(Jogador proprietario) { this.proprietario = proprietario; }

    public double getMultiplicadorDemanda() { return multiplicadorDemanda; }

    public double getTotalAluguelCobrado() { return totalAluguelCobrado; }

    @Override
    public String toString() {
        String dono = (proprietario == null) ? "Sem dono" : proprietario.getNome();
        return String.format("[%s] Compra: R$%.2f | Aluguel base: R$%.2f | Atual: R$%.2f | Demanda: %.1f | Dono: %s",
                nome, valorCompra, aluguelBase, calcularAluguel(), multiplicadorDemanda, dono);
    }
}

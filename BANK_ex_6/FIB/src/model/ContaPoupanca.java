package model;

public class ContaPoupanca implements Conta {
    private static final long serialVersionUID = 1L;

    private String numero;
    private String nome;
    private String bi;
    private double saldo;
    private double taxaPercentual; // ex: 0.02 para 2%

    public ContaPoupanca(String numero, String nome, String bi, double saldo, double taxaPercentual) {
        this.numero = numero;
        this.nome = nome;
        this.bi = bi;
        this.saldo = saldo;
        this.taxaPercentual = taxaPercentual;
    }

    @Override
    public double calcularTaxa() {
        return saldo * taxaPercentual;
    }

    @Override
    public String getNumero() {
        return numero;
    }

    @Override
    public String getTipo() {
        return "Conta Poupança";
    }

    @Override
    public double getSaldo() {
        return saldo;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public String getBi() {
        return bi;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}

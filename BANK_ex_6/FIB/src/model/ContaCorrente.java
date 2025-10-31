package model;

public class ContaCorrente implements Conta {
    private static final long serialVersionUID = 1L;

    private String numero;
    private String nome;
    private String bi;
    private double saldo;
    private double taxaFixa;

    public ContaCorrente(String numero, String nome, String bi, double saldo, double taxaFixa) {
        this.numero = numero;
        this.nome = nome;
        this.bi = bi;
        this.saldo = saldo;
        this.taxaFixa = taxaFixa;
    }

    @Override
    public double calcularTaxa() {
        return taxaFixa;
    }

    @Override
    public String getNumero() {
        return numero;
    }

    @Override
    public String getTipo() {
        return "Conta Corrente";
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

    // opcional: setters para operações futuras (depósito/saque)
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}

package model;

public class Freelancer implements Pagavel {
    private String nome;
    private double valorHora;
    private double horas;

    public Freelancer(String nome, double valorHora, double horas) {
        this.nome = nome;
        this.valorHora = valorHora;
        this.horas = horas;
    }

    @Override
    public double calcularPagamento() {
        return valorHora * horas;
    }

    @Override
    public String getNome() {
        return nome;
    }
}

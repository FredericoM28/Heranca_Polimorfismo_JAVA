package exercicio4;

import java.io.Serializable;

public class Funcionario implements Serializable {
    private String nome;
    protected double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + ", Salário: " + String.format("%.2f", salario);
    }
}


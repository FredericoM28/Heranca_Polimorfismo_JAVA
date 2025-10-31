package exercicio4;

public class Gerente extends Funcionario {
    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    public void aumentarSalario(double percentual) {
        this.salario += this.salario * (percentual / 100);
    }

    @Override
    public String toString() {
        return "Gerente - " + super.toString();
    }
}


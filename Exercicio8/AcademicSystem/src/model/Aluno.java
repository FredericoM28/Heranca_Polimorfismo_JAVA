package model;

/**
 * Classe Aluno
 * Herda de Pessoa e possui informações específicas do estudante.
 */
public class Aluno extends Pessoa {
    private String matricula;
    private String curso;
    private boolean bolseiro; // true = bolseiro, false = não-bolseiro
    private double notaFinal;
    private double mensalidadeBase = 5000; // valor base da mensalidade

    // Construtor
    public Aluno(String nome, int idade, String matricula, String curso, boolean bolseiro) {
        super(nome, idade);
        this.matricula = matricula;
        this.curso = curso;
        this.bolseiro = bolseiro;
    }

    // Define nota final e calcula regras de dispensa/pagamento
    public void setNotaFinal(double notaFinal) {
        this.notaFinal = notaFinal;
    }

    public double getNotaFinal() {
        return notaFinal;
    }

    // Cálculo da mensalidade com base nas regras
    public double calcularMensalidade() {
        if (bolseiro) {
            if (notaFinal >= 16) return 0; // dispensa total
            else return mensalidadeBase / 2; // paga metade
        } else {
            return mensalidadeBase; // paga sempre
        }
    }

    // Método polimórfico
    @Override
    public String getTipo() {
        return "Aluno";
    }

    @Override
    public String toString() {
        return nome + " - " + (bolseiro ? "Bolseiro" : "Não-Bolseiro") + " - Nota: " + notaFinal;
    }
}

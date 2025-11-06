package model;

import java.io.Serializable;

/**
 * Classe base Pessoa
 * Representa alguém dentro da instituição (aluno ou professor)
 */
public class Pessoa implements Serializable { // Serializable permite gravar em ficheiro
    protected String nome;
    protected int idade;

    // Construtor
    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public int getIdade() { return idade; }

    // Método genérico que será sobrescrito nas subclasses
    public String getTipo() {
        return "Pessoa";
    }
}

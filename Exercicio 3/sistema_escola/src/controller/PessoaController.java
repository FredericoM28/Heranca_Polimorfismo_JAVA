package controller;
import model.*;
import java.util.ArrayList;

public class PessoaController {
    private ArrayList<Pessoa> lista = new ArrayList<>();

    public void addPessoa(String nome, int idade) {
        lista.add(new Pessoa(nome, idade));
    }

    public void addAluno(String nome, int idade, String matricula) {
        lista.add(new Aluno(nome, idade, matricula));
    }

    public ArrayList<Pessoa> getLista() {
        return lista;
    }

    public void salvar() {
        PessoaDAO.salvar(lista);
    }

    public void carregar() {
        lista = PessoaDAO.carregar();
    }
}

package controller;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

import model.Pessoa;

/**
 * Controlador principal: faz a gestão de alunos, professores, e relatórios.
 */
public class AcademicoController {
    private List<Pessoa> pessoas = new ArrayList<>();

    // Adiciona uma nova pessoa
    public void adicionarPessoa(Pessoa p) {
        pessoas.add(p);
    }

    // Salva lista completa em ficheiro binário
    public void salvarEmFicheiro() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("dados.bin"))) {
            oos.writeObject(pessoas);
            System.out.println("Dados gravados com sucesso!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Lê lista do ficheiro binário
    public void carregarFicheiro() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("dados.bin"))) {
            pessoas = (List<Pessoa>) ois.readObject();
            System.out.println("Dados carregados!");
        } catch (Exception e) {
            System.out.println("Nenhum ficheiro encontrado ainda.");
        }
    }

    // Gera relatório com recursividade
    public String gerarRelatorio() {
        return gerarRecursivo(0, new StringBuilder()).toString();
    }

    // Método recursivo para percorrer a lista
    private StringBuilder gerarRecursivo(int i, StringBuilder sb) {
        if (i >= pessoas.size()) return sb;
        Pessoa p = pessoas.get(i);
        sb.append(p.getTipo()).append(": ").append(p.toString()).append("\n");
        return gerarRecursivo(i + 1, sb);
    }

    public List<Pessoa> getPessoas() {
        return pessoas;
    }
}

package controller;

import model.Conta;
import model.BancoDAO;

import java.util.ArrayList;

public class BancoController {
    private ArrayList<Conta> contas = new ArrayList<>();

    public void addConta(Conta c) {
        contas.add(c);
    }

    public ArrayList<Conta> getContas() {
        return contas;
    }

    public void salvar() {
        BancoDAO.salvar(contas);
    }

    public void carregar() {
        contas = BancoDAO.carregar();
    }

    // soma recursiva das taxas (Exercício pede recursividade)
    public double calcularTaxasTotais() {
        return calcularRecursivo(0);
    }

    private double calcularRecursivo(int index) {
        if (index >= contas.size()) return 0.0;
        return contas.get(index).calcularTaxa() + calcularRecursivo(index + 1);
    }

    // utilitário: checa existência de número de conta (para garantir unicidade)
    public boolean numeroExiste(String numero) {
        for (Conta c : contas) {
            if (c.getNumero().equals(numero)) return true;
        }
        return false;
    }
}

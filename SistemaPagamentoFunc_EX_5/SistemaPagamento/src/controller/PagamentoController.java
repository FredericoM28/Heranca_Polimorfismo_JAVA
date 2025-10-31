package controller;

import model.Pagavel;
import java.util.ArrayList;

public class PagamentoController {
    private ArrayList<Pagavel> lista = new ArrayList<>();

    public void add(Pagavel p) {
        lista.add(p);
    }

    public ArrayList<Pagavel> getLista() {
        return lista;
    }
}

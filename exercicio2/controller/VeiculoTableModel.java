package exercicio2.controller;

import exercicio2.model.abstrata.Veiculo;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class VeiculoTableModel extends AbstractTableModel {
    private List<Veiculo> veiculos;
    private String[] colunas = {"Marca", "Modelo", "Movimento"};

    public VeiculoTableModel(List<Veiculo> veiculos) {
        this.veiculos = veiculos;
    }

    @Override
    public int getRowCount() {
        return veiculos.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Veiculo veiculo = veiculos.get(rowIndex);
        switch (columnIndex) {
            case 0: return veiculo.getMarca();
            case 1: return veiculo.getModelo();
            case 2: return veiculo.mover();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }
}


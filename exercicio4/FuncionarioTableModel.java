package exercicio4;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class FuncionarioTableModel extends AbstractTableModel {
    private List<Funcionario> funcionarios;
    private String[] colunas = {"Tipo", "Nome", "Salário"};

    public FuncionarioTableModel(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }

    @Override
    public int getRowCount() {
        return funcionarios.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Funcionario funcionario = funcionarios.get(rowIndex);
        switch (columnIndex) {
            case 0: return funcionario.getClass().getSimpleName();
            case 1: return funcionario.getNome();
            case 2: return String.format("%.2f", funcionario.getSalario());
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }
}


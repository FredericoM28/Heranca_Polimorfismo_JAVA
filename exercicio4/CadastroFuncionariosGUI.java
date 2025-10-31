package exercicio4;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CadastroFuncionariosGUI extends JFrame {
    private JTextField nomeField;
    private JTextField salarioField;
    private JComboBox<String> tipoFuncionarioComboBox;
    private JTable funcionarioTable;
    private FuncionarioTableModel tableModel;
    private List<Funcionario> funcionarios;

    private final String FILE_NAME = "funcionarios.dat";

    public CadastroFuncionariosGUI() {
        super("Cadastro de Funcionários e Gerentes");
        funcionarios = new ArrayList<>();
        carregarFuncionarios();

        setLayout(new BorderLayout());

        // Painel de entrada
        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Nome:"));
        nomeField = new JTextField();
        inputPanel.add(nomeField);

        inputPanel.add(new JLabel("Salário:"));
        salarioField = new JTextField();
        inputPanel.add(salarioField);

        inputPanel.add(new JLabel("Tipo:"));
        tipoFuncionarioComboBox = new JComboBox<>(new String[]{"Funcionário", "Gerente"});
        inputPanel.add(tipoFuncionarioComboBox);

        JButton cadastrarButton = new JButton("Cadastrar");
        cadastrarButton.addActionListener(e -> cadastrarFuncionario());
        inputPanel.add(cadastrarButton);

        JButton calcularFolhaButton = new JButton("Calcular Folha Total (Recursivo)");
        calcularFolhaButton.addActionListener(e -> calcularFolhaTotal());
        inputPanel.add(calcularFolhaButton);

        add(inputPanel, BorderLayout.NORTH);

        // Tabela de funcionários
        tableModel = new FuncionarioTableModel(funcionarios);
        funcionarioTable = new JTable(tableModel);
        add(new JScrollPane(funcionarioTable), BorderLayout.CENTER);

        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void cadastrarFuncionario() {
        String nome = nomeField.getText();
        double salario;
        try {
            salario = Double.parseDouble(salarioField.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Salário inválido!", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String tipo = (String) tipoFuncionarioComboBox.getSelectedItem();

        Funcionario novoFuncionario = null;
        if ("Funcionário".equals(tipo)) {
            novoFuncionario = new Funcionario(nome, salario);
        } else if ("Gerente".equals(tipo)) {
            novoFuncionario = new Gerente(nome, salario);
        }

        if (novoFuncionario != null) {
            funcionarios.add(novoFuncionario);
            tableModel.fireTableDataChanged();
            salvarFuncionarios();
            nomeField.setText("");
            salarioField.setText("");
        }
    }

    private void salvarFuncionarios() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(funcionarios);
            JOptionPane.showMessageDialog(this, "Funcionários salvos com sucesso!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar funcionários: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarFuncionarios() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            funcionarios = (List<Funcionario>) ois.readObject();
            tableModel = new FuncionarioTableModel(funcionarios);
            if (funcionarioTable != null) {
                funcionarioTable.setModel(tableModel);
            }
        } catch (FileNotFoundException e) {
            funcionarios = new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar funcionários: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            funcionarios = new ArrayList<>();
        }
    }

    private void calcularFolhaTotal() {
        double totalSalarios = calcularFolhaTotalRecursivo(funcionarios, 0);
        JOptionPane.showMessageDialog(this, "Folha de Pagamento Total: " + String.format("%.2f", totalSalarios), "Folha Total", JOptionPane.INFORMATION_MESSAGE);
    }

    private double calcularFolhaTotalRecursivo(List<Funcionario> lista, int index) {
        if (index >= lista.size()) {
            return 0.0;
        } else {
            return lista.get(index).getSalario() + calcularFolhaTotalRecursivo(lista, index + 1);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CadastroFuncionariosGUI::new);
    }
}


package exercicio2.view;

import exercicio2.model.Bicicleta;
import exercicio2.model.Carro;
import exercicio2.controller.VeiculoTableModel;
import exercicio2.model.abstrata.Veiculo;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CadastroVeiculosGUI extends JFrame {
    private JTextField marcaField;
    private JTextField modeloField;
    private JComboBox<String> tipoVeiculoComboBox;
    private JTable veiculoTable;
    private VeiculoTableModel tableModel;
    private JTextArea movimentosTextArea;
    private List<Veiculo> veiculos;

    private final String FILE_NAME = "veiculos.dat";

    public CadastroVeiculosGUI() {
        super("Cadastro de Veículos");
        veiculos = new ArrayList<>();
        carregarVeiculos();

        setLayout(new BorderLayout());

        // Painel de entrada
        JPanel inputPanel = new JPanel(new GridLayout(4, 2));
        inputPanel.add(new JLabel("Marca:"));
        marcaField = new JTextField();
        inputPanel.add(marcaField);

        inputPanel.add(new JLabel("Modelo:"));
        modeloField = new JTextField();
        inputPanel.add(modeloField);

        inputPanel.add(new JLabel("Tipo:"));
        tipoVeiculoComboBox = new JComboBox<>(new String[]{"Carro", "Bicicleta"});
        inputPanel.add(tipoVeiculoComboBox);

        JButton cadastrarButton = new JButton("Cadastrar");
        cadastrarButton.addActionListener(e -> cadastrarVeiculo());
        inputPanel.add(cadastrarButton);

        JButton mostrarTodosButton = new JButton("Mostrar Todos (Recursivo)");
        mostrarTodosButton.addActionListener(e -> mostrarMovimentosRecursivo());
        inputPanel.add(mostrarTodosButton);

        add(inputPanel, BorderLayout.NORTH);

        // Tabela de veículos
        tableModel = new VeiculoTableModel(veiculos);
        veiculoTable = new JTable(tableModel);
        add(new JScrollPane(veiculoTable), BorderLayout.CENTER);

        // Área de texto para movimentos
        movimentosTextArea = new JTextArea(5, 20);
        movimentosTextArea.setEditable(false);
        add(new JScrollPane(movimentosTextArea), BorderLayout.SOUTH);

        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void cadastrarVeiculo() {
        String marca = marcaField.getText();
        String modelo = modeloField.getText();
        String tipo = (String) tipoVeiculoComboBox.getSelectedItem();

        Veiculo novoVeiculo = null;
        if ("Carro".equals(tipo)) {
            novoVeiculo = new Carro(marca, modelo);
        } else if ("Bicicleta".equals(tipo)) {
            novoVeiculo = new Bicicleta(marca, modelo);
        }

        if (novoVeiculo != null) {
            veiculos.add(novoVeiculo);
            tableModel.fireTableDataChanged();
            salvarVeiculos();
            marcaField.setText("");
            modeloField.setText("");
        }
    }

    private void salvarVeiculos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(veiculos);
            JOptionPane.showMessageDialog(this, "Veículos salvos com sucesso!");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar veículos: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void carregarVeiculos() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            veiculos = (List<Veiculo>) ois.readObject();
            tableModel = new VeiculoTableModel(veiculos);
            if (veiculoTable != null) {
                veiculoTable.setModel(tableModel);
            }
        } catch (FileNotFoundException e) {
            veiculos = new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(this, "Erro ao carregar veículos: " + e.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
            veiculos = new ArrayList<>();
        }
    }

    private void mostrarMovimentosRecursivo() {
        movimentosTextArea.setText("");
        if (veiculos.isEmpty()) {
            movimentosTextArea.append("Nenhum veículo cadastrado para mostrar movimentos.");
        } else {
            mostrarMovimentosRecursivoHelper(veiculos, 0);
        }
    }

    private void mostrarMovimentosRecursivoHelper(List<Veiculo> lista, int index) {
        if (index < lista.size()) {
            Veiculo veiculo = lista.get(index);
            movimentosTextArea.append(veiculo.getMarca() + " " + veiculo.getModelo() + ": " + veiculo.mover() + "\n");
            mostrarMovimentosRecursivoHelper(lista, index + 1);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CadastroVeiculosGUI::new);
    }
}


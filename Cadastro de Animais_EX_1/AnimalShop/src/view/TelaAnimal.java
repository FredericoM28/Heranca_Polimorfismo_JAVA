package view;

import controller.SistemaController;
import model.Animal;
import model.Cachorro;
import model.Gato;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;

public class TelaAnimal extends JFrame {

    private JTextField nomeField, idadeField;
    private JComboBox<String> tipoComboBox;
    private JTable tabela;
    private DefaultTableModel tableModel;
    private SistemaController controller;

    public TelaAnimal() {
        super("🐾 Cadastro de Animais 🐾");
        controller = new SistemaController();

        // Aumentei o tamanho inicial para mostrar tudo
        setSize(700, 600);
        setMinimumSize(new Dimension(700, 600)); // evita que fique menor que o necessário
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ----- Painel de Boas-vindas -----
        JPanel welcomePanel = new JPanel();
        welcomePanel.setBackground(new Color(230, 245, 255));
        welcomePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        welcomePanel.setLayout(new GridLayout(2, 1));

        JLabel welcomeLabel = new JLabel(" Bem-vindo, Pete Deel!", SwingConstants.CENTER);
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        JLabel subLabel = new JLabel("Cadastre seus animais de forma rapida e divertida ", SwingConstants.CENTER);
        subLabel.setFont(new Font("Arial", Font.ITALIC, 16));

        welcomePanel.add(welcomeLabel);
        welcomePanel.add(subLabel);

        add(welcomePanel, BorderLayout.NORTH);

        // ----- Formulário -----
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Informações do Animal"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Nome
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Nome:"), gbc);
        nomeField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(nomeField, gbc);

        // Idade
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Idade:"), gbc);
        idadeField = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(idadeField, gbc);

        // Tipo
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Tipo:"), gbc);
        tipoComboBox = new JComboBox<>(new String[]{"Cachorro", "Gato"});
        gbc.gridx = 1;
        formPanel.add(tipoComboBox, gbc);

        // Botões
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
        JButton salvarBtn = new JButton("➕ Salvar");
        JButton listarBtn = new JButton("📋 Listar Todos");
        JButton limparBtn = new JButton("🧹 Limpar");

        buttonPanel.add(salvarBtn);
        buttonPanel.add(listarBtn);
        buttonPanel.add(limparBtn);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        add(formPanel, BorderLayout.CENTER);

        // ----- Tabela -----
        tableModel = new DefaultTableModel(new Object[]{"Nome", "Idade", "Tipo"}, 0);
        tabela = new JTable(tableModel);
        tabela.setRowHeight(28);
        tabela.setFont(new Font("Arial", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(tabela);
        scrollPane.setPreferredSize(new Dimension(650, 250)); // garante que a tabela seja grande o suficiente

        add(scrollPane, BorderLayout.SOUTH);

        // ----- Eventos -----
        salvarBtn.addActionListener(this::salvarAnimal);
        listarBtn.addActionListener(this::listarAnimais);
        limparBtn.addActionListener(e -> limparCampos());

        // Carregar tabela inicialmente
        listarAnimais(null);
    }

    private void salvarAnimal(ActionEvent e) {
        String nome = nomeField.getText().trim();
        String idadeTxt = idadeField.getText().trim();
        String tipo = (String) tipoComboBox.getSelectedItem();

        if (nome.isEmpty() || idadeTxt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Preencha todos os campos!");
            return;
        }

        int idade;
        try {
            idade = Integer.parseInt(idadeTxt);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Idade deve ser um número!");
            return;
        }

        Animal animal;
        if ("Cachorro".equals(tipo)) animal = new Cachorro(nome, idade, tipo);
        else animal = new Gato(nome, idade, tipo);

        controller.cadastrarAnimal(animal);
        listarAnimais(null);
        limparCampos();
        JOptionPane.showMessageDialog(this, "✅ Animal cadastrado com sucesso!");
    }

    private void listarAnimais(ActionEvent e) {
        tableModel.setRowCount(0);
        for (Animal a : controller.listarAnimais()) {
            tableModel.addRow(new Object[]{a.getNome(), a.getIdade(), a.getTipo()});
        }
    }

    private void limparCampos() {
        nomeField.setText("");
        idadeField.setText("");
        tipoComboBox.setSelectedIndex(0);
    }
}

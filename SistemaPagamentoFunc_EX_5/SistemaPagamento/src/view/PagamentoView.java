package view;

import controller.PagamentoController;
import model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PagamentoView extends JFrame {

    private JTextField txtNome, txtSalario, txtValorHora, txtHoras;
    private JComboBox<String> comboTipo;
    private JTable tabela;
    private DefaultTableModel modelo;

    PagamentoController controller = new PagamentoController();

    public PagamentoView() {
        setTitle("Sistema de Pagamentos");
        setSize(700, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // === CORES ===
        Color azul = new Color(30, 90, 160);
        Color cinzaClaro = new Color(245, 245, 245);

        JPanel painel = new JPanel(new BorderLayout());
        painel.setBackground(cinzaClaro);
        painel.setBorder(new EmptyBorder(10, 10, 10, 10));
        add(painel);

        // Top Panel Form
        JPanel form = new JPanel();
        form.setLayout(new GridLayout(3, 4, 8, 8));
        form.setBackground(Color.white);
        form.setBorder(BorderFactory.createTitledBorder("Cadastro de Pagáveis"));

        comboTipo = new JComboBox<>(new String[]{"Funcionário", "Freelancer"});
        txtNome = new JTextField();
        txtSalario = new JTextField();
        txtValorHora = new JTextField();
        txtHoras = new JTextField();

        form.add(new JLabel("Tipo:"));         form.add(comboTipo);
        form.add(new JLabel("Nome:"));         form.add(txtNome);
        form.add(new JLabel("Salário Fixo:")); form.add(txtSalario);
        form.add(new JLabel("Valor/Hora:"));   form.add(txtValorHora);
        form.add(new JLabel("Horas:"));        form.add(txtHoras);

        painel.add(form, BorderLayout.NORTH);

        // Table
        modelo = new DefaultTableModel(new Object[]{"Nome", "Tipo", "Pagamento"}, 0);
        tabela = new JTable(modelo);
        painel.add(new JScrollPane(tabela), BorderLayout.CENTER);

        // Buttons
        JPanel botoes = new JPanel();
        botoes.setBackground(cinzaClaro);

        JButton btnAdd = new JButton("Cadastrar");
        JButton btnCalcular = new JButton("Calcular Pagamentos");

        estilizarBotao(btnAdd, azul);
        estilizarBotao(btnCalcular, azul);

        botoes.add(btnAdd);
        botoes.add(btnCalcular);

        painel.add(botoes, BorderLayout.SOUTH);

        // Action — Cadastro
        btnAdd.addActionListener(e -> {
            String tipo = comboTipo.getSelectedItem().toString();
            String nome = txtNome.getText();

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Informe o nome!");
                return;
            }

            try {
                if (tipo.equals("Funcionário")) {
                    double salario = Double.parseDouble(txtSalario.getText());
                    controller.add(new Funcionario(nome, salario));
                } else {
                    double valorH = Double.parseDouble(txtValorHora.getText());
                    double horas = Double.parseDouble(txtHoras.getText());
                    controller.add(new Freelancer(nome, valorH, horas));
                }
                atualizarTabela(false);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Valores inválidos!");
            }
        });

        // Action – Calcular
        btnCalcular.addActionListener(e -> atualizarTabela(true));

        setVisible(true);
    }

    private void atualizarTabela(boolean calcular) {
        modelo.setRowCount(0);
        for (Pagavel p : controller.getLista()) {
            String tipo = p instanceof Funcionario ? "Funcionário" : "Freelancer";
            double valor = calcular ? p.calcularPagamento() : 0;
            modelo.addRow(new Object[]{p.getNome(), tipo, calcular ? valor : ""});
        }
    }

    private void estilizarBotao(JButton btn, Color azul) {
        btn.setBackground(azul);
        btn.setForeground(Color.white);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(160, 35));
    }

    public static void main(String[] args) {
        new PagamentoView();
    }
}

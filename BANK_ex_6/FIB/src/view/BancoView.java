package view;

import controller.BancoController;
import model.Conta;
import model.ContaCorrente;
import model.ContaPoupanca;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Random;

public class BancoView extends JFrame {

    private JTextField txtNome, txtBi, txtSaldo, txtTaxa;
    private JComboBox<String> comboTipo;
    private JTable tabela;
    private DefaultTableModel modelo;

    private BancoController controller = new BancoController();
    private Random random = new Random();

    public BancoView() {
        setTitle("FIB - Full Investment Bank");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // cores
        Color azul = new Color(20, 85, 160);
        Color cinzaClaro = new Color(245, 245, 245);
        Color branco = Color.WHITE;

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBackground(cinzaClaro);
        root.setBorder(new EmptyBorder(12, 12, 12, 12));
        setContentPane(root);

        // topo - título
        JLabel titulo = new JLabel("FIB  —  Full Investment Bank");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(azul);
        root.add(titulo, BorderLayout.NORTH);

        // FORM (lado esquerdo)
        JPanel painelCentro = new JPanel(new BorderLayout(8,8));
        painelCentro.setBackground(cinzaClaro);
        root.add(painelCentro, BorderLayout.CENTER);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(branco);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220,220,220)),
                BorderFactory.createEmptyBorder(12,12,12,12)
        ));
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6,6,6,6);
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.HORIZONTAL;

        // Campos
        comboTipo = new JComboBox<>(new String[]{"Conta Corrente", "Conta Poupança"});
        txtNome = new JTextField();
        txtBi = new JTextField();
        txtSaldo = new JTextField();
        txtTaxa = new JTextField();

        int row = 0;
        g.gridx = 0; g.gridy = row; form.add(new JLabel("Tipo:"), g);
        g.gridx = 1; g.gridy = row++; form.add(comboTipo, g);

        g.gridx = 0; g.gridy = row; form.add(new JLabel("Nome:"), g);
        g.gridx = 1; g.gridy = row++; form.add(txtNome, g);

        g.gridx = 0; g.gridy = row; form.add(new JLabel("BI (12 dígitos + letra):"), g);
        g.gridx = 1; g.gridy = row++; form.add(txtBi, g);

        g.gridx = 0; g.gridy = row; form.add(new JLabel("Saldo:"), g);
        g.gridx = 1; g.gridy = row++; form.add(txtSaldo, g);

        g.gridx = 0; g.gridy = row; form.add(new JLabel("Taxa (fixa ou % ex: 0.02):"), g);
        g.gridx = 1; g.gridy = row++; form.add(txtTaxa, g);

        painelCentro.add(form, BorderLayout.WEST);

        // Tabela (direita)
        modelo = new DefaultTableModel(new Object[]{"Conta", "Nome", "BI", "Tipo", "Saldo", "Taxa Calculada"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabela = new JTable(modelo);
        tabela.setFillsViewportHeight(true);
        JScrollPane sp = new JScrollPane(tabela);
        sp.setPreferredSize(new Dimension(480, 300));
        painelCentro.add(sp, BorderLayout.EAST);

        // botoes - rodapé
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 8));
        botoes.setBackground(cinzaClaro);

        JButton btnCadastrar = new JButton("Cadastrar");
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCarregar = new JButton("Carregar");
        JButton btnTaxas = new JButton("Calcular Taxas Totais");

        estilizarBotao(btnCadastrar, azul);
        estilizarBotao(btnSalvar, azul);
        estilizarBotao(btnCarregar, azul);
        estilizarBotao(btnTaxas, azul);

        botoes.add(btnCadastrar);
        botoes.add(btnSalvar);
        botoes.add(btnCarregar);
        botoes.add(btnTaxas);

        root.add(botoes, BorderLayout.SOUTH);

        // ações
        btnCadastrar.addActionListener(e -> cadastrarConta());
        btnSalvar.addActionListener(e -> {
            controller.salvar();
            JOptionPane.showMessageDialog(this, "Contas salvas em arquivo.");
        });
        btnCarregar.addActionListener(e -> {
            controller.carregar();
            atualizarTabela(false);
            JOptionPane.showMessageDialog(this, "Contas carregadas do ficheiro.");
        });
        btnTaxas.addActionListener(e -> {
            double total = controller.calcularTaxasTotais();
            atualizarTabela(true);
            JOptionPane.showMessageDialog(this, String.format("Taxas Totais = %.2f", total));
        });

        // exibir
        setVisible(true);
    }

    private void estilizarBotao(JButton b, Color bg) {
        b.setBackground(bg);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(new Font("Segoe UI", Font.BOLD, 12));
        b.setPreferredSize(new Dimension(160, 34));
    }

    // Gera número de conta único com 9 dígitos (verifica duplicatas no controller)
    private String gerarNumeroUnico() {
        String numero;
        do {
            int n = randomInt(0, 999_999_999);
            numero = String.format("%09d", n);
        } while (controller.numeroExiste(numero));
        return numero;
    }

    private int randomInt(int min, int maxInclusive) {
        return min + (int) (Math.random() * (maxInclusive - min + 1));
    }

    // Validação BI: 12 dígitos seguidos de UMA letra maiúscula
    private boolean validarBI(String bi) {
        if (bi == null) return false;
        return bi.matches("\\d{12}[A-Z]");
    }

    private void cadastrarConta() {
        try {
            String tipo = (String) comboTipo.getSelectedItem();
            String nome = txtNome.getText().trim();
            String bi = txtBi.getText().trim();
            String saldoStr = txtSaldo.getText().trim();
            String taxaStr = txtTaxa.getText().trim();

            if (nome.isEmpty() || bi.isEmpty() || saldoStr.isEmpty() || taxaStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
                return;
            }

            if (!validarBI(bi)) {
                JOptionPane.showMessageDialog(this, "BI inválido. Deve ser 12 dígitos seguidos de 1 letra maiúscula (ex: 012345678901A).");
                return;
            }

            double saldo = Double.parseDouble(saldoStr);
            double taxa = Double.parseDouble(taxaStr);

            String numero = gerarNumeroUnico();

            if ("Conta Corrente".equals(tipo)) {
                Conta c = new ContaCorrente(numero, nome, bi, saldo, taxa);
                controller.addConta(c);
            } else {
                // taxa percentual esperado como 0.02 para 2% — usuario deve fornecer nesse formato
                Conta c = new ContaPoupanca(numero, nome, bi, saldo, taxa);
                controller.addConta(c);
            }

            atualizarTabela(false);
            limparCampos();
            JOptionPane.showMessageDialog(this, "Conta criada: " + numero);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Saldo ou taxa inválidos (use ponto para decimais).");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao criar conta: " + ex.getMessage());
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtBi.setText("");
        txtSaldo.setText("");
        txtTaxa.setText("");
    }

    private void atualizarTabela(boolean calcular) {
        modelo.setRowCount(0);
        for (Conta c : controller.getContas()) {
            Object taxaCalc = calcular ? String.format("%.2f", c.calcularTaxa()) : "";
            modelo.addRow(new Object[]{
                    c.getNumero(),
                    c.getNome(),
                    c.getBi(),
                    c.getTipo(),
                    String.format("%.2f", c.getSaldo()),
                    taxaCalc
            });
        }
    }

    public static void main(String[] args) {
        // roda Swing na Event Dispatch Thread
        SwingUtilities.invokeLater(BancoView::new);
    }
}

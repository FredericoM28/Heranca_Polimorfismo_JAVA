package view;

import javax.swing.*;

import controller.AcademicoController;
import model.Aluno;
import model.Professor;

import java.awt.*;

/**
 * Tela de Gestão de Alunos e Professores - Versão visual melhorada.
 * Inclui campos de entrada e área de relatório colorida.
 */
public class TelaGestao extends JFrame {
    private AcademicoController controller = new AcademicoController();

    private JTextField nomeField, idadeField, campoExtra1, campoExtra2, campoExtra3;
    private JComboBox<String> tipoCombo;
    private JTextArea areaRelatorio;

    public TelaGestao() {
        setTitle("Gestão Acadêmica - Funda Inc.");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 247, 255));
        setLayout(new BorderLayout(10, 10));

        // Painel de cadastro
        JPanel painelCadastro = new JPanel(new GridLayout(7, 2, 8, 8));
        painelCadastro.setBorder(BorderFactory.createTitledBorder("Cadastro de Pessoas"));
        painelCadastro.setBackground(new Color(240, 245, 255));

        painelCadastro.add(new JLabel("Tipo:"));
        tipoCombo = new JComboBox<>(new String[]{"Aluno (Bolseiro)", "Aluno (Não-Bolseiro)", "Professor"});
        painelCadastro.add(tipoCombo);

        painelCadastro.add(new JLabel("Nome:"));
        nomeField = new JTextField();
        painelCadastro.add(nomeField);

        painelCadastro.add(new JLabel("Idade:"));
        idadeField = new JTextField();
        painelCadastro.add(idadeField);

        painelCadastro.add(new JLabel("Campo 1 (Curso/Disciplina):"));
        campoExtra1 = new JTextField();
        painelCadastro.add(campoExtra1);

        painelCadastro.add(new JLabel("Campo 2 (Matrícula/Salário):"));
        campoExtra2 = new JTextField();
        painelCadastro.add(campoExtra2);

        painelCadastro.add(new JLabel("Campo 3 (Nota Final):"));
        campoExtra3 = new JTextField();
        painelCadastro.add(campoExtra3);

        // Botão de cadastro
        JButton btnCadastrar = new JButton("Cadastrar");
        btnCadastrar.setBackground(new Color(70, 130, 180));
        btnCadastrar.setForeground(Color.WHITE);
        painelCadastro.add(btnCadastrar);

        // Botão de relatório
        JButton btnRelatorio = new JButton("Gerar Relatório");
        btnRelatorio.setBackground(new Color(100, 149, 237));
        btnRelatorio.setForeground(Color.WHITE);
        painelCadastro.add(btnRelatorio);

        add(painelCadastro, BorderLayout.NORTH);

        // Área de relatório
        areaRelatorio = new JTextArea();
        areaRelatorio.setFont(new Font("Consolas", Font.PLAIN, 14));
        areaRelatorio.setEditable(false);
        areaRelatorio.setBackground(new Color(250, 250, 255));
        areaRelatorio.setBorder(BorderFactory.createTitledBorder("Relatórios"));

        add(new JScrollPane(areaRelatorio), BorderLayout.CENTER);

        // Rodapé com botões
        JPanel painelRodape = new JPanel();
        painelRodape.setBackground(new Color(235, 240, 250));
        JButton btnSalvar = new JButton("Salvar Dados");
        JButton btnCarregar = new JButton("Carregar Dados");
        JButton btnVoltar = new JButton("Voltar");

        estilizarBotao(btnSalvar);
        estilizarBotao(btnCarregar);
        estilizarBotao(btnVoltar);

        painelRodape.add(btnSalvar);
        painelRodape.add(btnCarregar);
        painelRodape.add(btnVoltar);

        add(painelRodape, BorderLayout.SOUTH);

        // Ações
        btnCadastrar.addActionListener(e -> cadastrarPessoa());
        btnRelatorio.addActionListener(e -> areaRelatorio.setText(controller.gerarRelatorio()));
        btnSalvar.addActionListener(e -> controller.salvarEmFicheiro());
        btnCarregar.addActionListener(e -> controller.carregarFicheiro());
        btnVoltar.addActionListener(e -> {
            new TelaPrincipal().setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    private void estilizarBotao(JButton btn) {
        btn.setBackground(new Color(60, 100, 180));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setPreferredSize(new Dimension(130, 35));
    }

    private void cadastrarPessoa() {
        try {
            String nome = nomeField.getText();
            int idade = Integer.parseInt(idadeField.getText());
            String tipo = (String) tipoCombo.getSelectedItem();

            if (tipo.startsWith("Aluno")) {
                String curso = campoExtra1.getText();
                String matricula = campoExtra2.getText();
                double nota = Double.parseDouble(campoExtra3.getText());
                boolean bolseiro = tipo.contains("Bolseiro");

                Aluno a = new Aluno(nome, idade, matricula, curso, bolseiro);
                a.setNotaFinal(nota);
                controller.adicionarPessoa(a);

            } else { // Professor
                String disciplina = campoExtra1.getText();
                double salario = Double.parseDouble(campoExtra2.getText());

                Professor p = new Professor(nome, idade, disciplina, salario);
                controller.adicionarPessoa(p);
            }

            JOptionPane.showMessageDialog(this, "Cadastro realizado com sucesso!");
            limparCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao cadastrar: " + ex.getMessage());
        }
    }

    private void limparCampos() {
        nomeField.setText("");
        idadeField.setText("");
        campoExtra1.setText("");
        campoExtra2.setText("");
        campoExtra3.setText("");
    }
}

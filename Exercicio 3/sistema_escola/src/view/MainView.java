package view;

import controller.PessoaController;
import model.Pessoa;
import model.Aluno;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainView extends JFrame {
    private JTextField txtNome, txtIdade, txtMatricula;
    private JTable tabela;
    private DefaultTableModel modelo;

    PessoaController controller = new PessoaController();

    public MainView() {
        setTitle("Cadastro de Pessoas e Alunos");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null); // simula drag & drop!

        JLabel lblNome = new JLabel("Nome:");
        lblNome.setBounds(10, 10, 100, 20);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(100, 10, 150, 20);
        add(txtNome);

        JLabel lblIdade = new JLabel("Idade:");
        lblIdade.setBounds(10, 40, 100, 20);
        add(lblIdade);

        txtIdade = new JTextField();
        txtIdade.setBounds(100, 40, 150, 20);
        add(txtIdade);

        JLabel lblMat = new JLabel("Matrícula (Aluno):");
        lblMat.setBounds(10, 70, 120, 20);
        add(lblMat);

        txtMatricula = new JTextField();
        txtMatricula.setBounds(130, 70, 120, 20);
        add(txtMatricula);

        JButton btnPessoa = new JButton("Adicionar Pessoa");
        btnPessoa.setBounds(10, 100, 150, 25);
        add(btnPessoa);

        JButton btnAluno = new JButton("Adicionar Aluno");
        btnAluno.setBounds(170, 100, 150, 25);
        add(btnAluno);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(330, 10, 100, 25);
        add(btnSalvar);

        JButton btnCarregar = new JButton("Carregar");
        btnCarregar.setBounds(330, 40, 100, 25);
        add(btnCarregar);

        modelo = new DefaultTableModel(new Object[]{"Nome", "Idade", "Matrícula/Tipo"}, 0);
        tabela = new JTable(modelo);
        JScrollPane sp = new JScrollPane(tabela);
        sp.setBounds(10, 140, 560, 200);
        add(sp);

        // Ações
        btnPessoa.addActionListener(e -> {
            controller.addPessoa(txtNome.getText(), Integer.parseInt(txtIdade.getText()));
            atualizarTabela();
        });

        btnAluno.addActionListener(e -> {
            controller.addAluno(txtNome.getText(), Integer.parseInt(txtIdade.getText()), txtMatricula.getText());
            atualizarTabela();
        });

        btnSalvar.addActionListener(e -> controller.salvar());
        btnCarregar.addActionListener(e -> {
            controller.carregar();
            atualizarTabela();
        });

        setVisible(true);
    }

    private void atualizarTabela() {
        modelo.setRowCount(0);
        for (Pessoa p : controller.getLista()) {
            if (p instanceof Aluno) {
                Aluno a = (Aluno) p;
                modelo.addRow(new Object[]{a.getNome(), a.getIdade(), a.getMatricula()});
            } else {
                modelo.addRow(new Object[]{p.getNome(), p.getIdade(), "Pessoa"});
            }
        }
    }

    public static void main(String[] args) {
        new MainView();
    }
}

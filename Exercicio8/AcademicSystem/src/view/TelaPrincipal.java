package view;
import javax.swing.*;
import java.awt.*;

/**
 * Tela Principal - Menu inicial do sistema.
 * Estilo visual azul e branco, com centralização e botões grandes.
 */
public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("🎓 Funda Inc. - Sistema Acadêmico");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Painel principal com cor de fundo
        JPanel painel = new JPanel();
        painel.setBackground(new Color(230, 240, 255)); // azul clarinho
        painel.setLayout(new BorderLayout());

        // Título grande
        JLabel titulo = new JLabel("Sistema Acadêmico - Funda Inc.", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        titulo.setForeground(new Color(30, 60, 120));
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // Botão principal
        JButton btnGestao = new JButton("Entrar na Gestão Acadêmica");
        btnGestao.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnGestao.setBackground(new Color(70, 130, 180));
        btnGestao.setForeground(Color.WHITE);
        btnGestao.setFocusPainted(false);
        btnGestao.setPreferredSize(new Dimension(250, 50));

        // Painel central para centralizar o botão
        JPanel centro = new JPanel();
        centro.setBackground(new Color(230, 240, 255));
        centro.add(btnGestao);

        painel.add(titulo, BorderLayout.NORTH);
        painel.add(centro, BorderLayout.CENTER);

        add(painel);

        // Ação do botão
        btnGestao.addActionListener(e -> {
            new TelaGestao().setVisible(true);
            dispose(); // fecha a tela inicial
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new TelaPrincipal();
    }
}

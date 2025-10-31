package controller;

import javax.swing.SwingUtilities;
import view.TelaAnimal;  

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TelaAnimal form = new TelaAnimal();
            form.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);
            form.setSize(500, 400);
            form.setVisible(true);
        });
    }
}

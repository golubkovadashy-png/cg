package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import javax.swing.*;

public class Fortochka extends JDialog {
    public Fortochka() {
        setTitle("Computer Graphics - Task 1");
        setContentPane(new DrawPanel());
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Fortochka dialog = new Fortochka();
            dialog.setVisible(true);
        });
    }
}

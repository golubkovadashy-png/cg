package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import javax.swing.*;
import java.awt.*;

public class Fortochka extends JFrame {

    public Fortochka() {
        setTitle("Landscape");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(new DrawPanel(), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setResizable(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Fortochka window = new Fortochka();
            window.setVisible(true);
        });
    }
}

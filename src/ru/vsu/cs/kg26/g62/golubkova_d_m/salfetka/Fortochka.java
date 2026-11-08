package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import javax.swing.*;
import java.awt.*;

public class Fortochka extends JFrame {

    public Fortochka() {
        setTitle("Landscape");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DrawPanel drawPanel = new DrawPanel();
        drawPanel.setPreferredSize(new Dimension(900, 700));

        add(drawPanel, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        Fortochka window = new Fortochka();
        window.setVisible(true);
    }
}

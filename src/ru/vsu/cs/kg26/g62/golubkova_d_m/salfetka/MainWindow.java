package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture.World;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private JPanel contentPane;
    private JPanel drawArea;

    public MainWindow() {
        // В IntelliJ эти поля создаются из MainWindow.form.
        // Проверка ниже оставлена, чтобы проект работал и без UI Designer instrumentation.
        if (contentPane == null || drawArea == null) {
            createFallbackUI();
        }

        setContentPane(contentPane);
        setTitle("Computer Graphics - Task 1");

        World world = new World(900, 700);
        DrawPanel drawPanel = new DrawPanel(world);

        drawArea.setLayout(new BorderLayout());
        drawArea.add(drawPanel, BorderLayout.CENTER);
    }

    private void createFallbackUI() {
        contentPane = new JPanel(new BorderLayout());
        drawArea = new JPanel(new BorderLayout());
        contentPane.add(drawArea, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                MainWindow frame = new MainWindow();
                frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
                frame.pack();
                frame.setMinimumSize(new Dimension(360, 280));
                frame.setResizable(true);
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            }
        });
    }
}

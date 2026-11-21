package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture.World;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JDialog {
    private JPanel contentPane;
    private JPanel drawArea;

    public MainWindow() {
        // В IntelliJ эти поля создаются из MainWindow.form.
        // Проверка ниже оставлена, чтобы проект работал и без UI Designer instrumentation.
        if (contentPane == null || drawArea == null) {
            createFallbackUI();
        }

        setContentPane(contentPane);
        setModal(true);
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
        MainWindow frame = new MainWindow();

        // Для JDialog используется DISPOSE_ON_CLOSE.
        // После закрытия единственного окна JVM завершается автоматически.
        frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

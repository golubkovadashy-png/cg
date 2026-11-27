package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture.World;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DrawPanel extends JPanel {
    private World w;
    private Timer t;

    public DrawPanel(World world) {
        w = world;

        setPreferredSize(new Dimension(w.getWidth(), w.getHeight()));
        setBackground(Color.WHITE);

        // 40 мс = примерно 25 обновлений в секунду.
        t = new Timer(40, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                w.update(0.04);
                repaint();
            }
        });
        t.start();

        // По клику создаём новую случайную конфигурацию сцены:
        // облака, горы, лодки и лес.
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                w.reinitialize();
                repaint();
            }
        });
    }

    @Override
    protected void paintComponent(Graphics gr) {
        Graphics2D g = (Graphics2D) gr;

        g.setColor(Color.WHITE);
        g.clearRect(0, 0, getWidth(), getHeight());

        w.draw(g);
    }
}

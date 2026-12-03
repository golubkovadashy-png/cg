package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture.World;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture.Updatable;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.UpdateManager;
import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {
    private final World w;
    private final UpdateManager um;

    public DrawPanel(World world) {
        w = world;
        setPreferredSize(new Dimension(w.getWidth(), w.getHeight()));
        setBackground(Color.BLACK);
        um = new UpdateManager(40, new Updatable() {
            @Override
            public void update(double dt) {
                w.update(dt);
                repaint();
            }
        });
    }

    @Override
    public void addNotify() {
        super.addNotify();
        um.start();
    }

    @Override
    public void removeNotify() {
        um.stop();
        super.removeNotify();
    }

    @Override
    protected void paintComponent(Graphics gr) {
        super.paintComponent(gr);
        Graphics2D g = (Graphics2D) gr;
        if (getWidth() > 0 && getHeight() > 0) {
            w.draw(g, getWidth(), getHeight());
        }
    }
}

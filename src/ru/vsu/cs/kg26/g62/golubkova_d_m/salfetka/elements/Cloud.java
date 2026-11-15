package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import java.awt.*;

public class Cloud {
    private int x;
    private int y;
    private int size;

    public Cloud(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(225, 180, 175));

        g.fillOval(x - size / 2, y,
                size * 2 / 3, size / 4);

        g.fillOval(x - size / 4, y - size / 8,
                size / 2, size / 3);

        g.fillOval(x, y,
                size * 2 / 3, size / 4);
    }

    public void move(int dx) {
        x += dx;
    }
}

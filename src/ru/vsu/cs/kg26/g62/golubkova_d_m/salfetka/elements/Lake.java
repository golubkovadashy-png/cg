package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import java.awt.*;

public class Lake {
    private int width;
    private int height;

    public Lake(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void draw(Graphics2D g) {
        GradientPaint water = new GradientPaint(
                0, height / 2, new Color(75, 95, 125),
                0, height, new Color(30, 50, 70)
        );

        g.setPaint(water);
        g.fillRect(0, height / 2, width, height / 2);
    }
}

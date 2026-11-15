package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import java.awt.*;

public class Sky {
    private int width;
    private int height;

    public Sky(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void draw(Graphics2D g) {
        GradientPaint skyColor = new GradientPaint(
                0, 0, new Color(50, 55, 110),
                0, height / 2, new Color(245, 150, 105)
        );

        g.setPaint(skyColor);
        g.fillRect(0, 0, width, height / 2);
    }
}

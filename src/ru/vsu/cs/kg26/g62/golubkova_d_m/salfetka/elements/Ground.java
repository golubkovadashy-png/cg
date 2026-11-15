package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import java.awt.*;

public class Ground {
    private int width;
    private int height;

    public Ground(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(30, 45, 40));

        Polygon ground = new Polygon();
        ground.addPoint(0, height * 3 / 4);
        ground.addPoint(width / 5, height * 7 / 10);
        ground.addPoint(width * 2 / 5, height * 4 / 5);
        ground.addPoint(width * 3 / 5, height * 3 / 4);
        ground.addPoint(width, height * 4 / 5);
        ground.addPoint(width, height);
        ground.addPoint(0, height);

        g.fillPolygon(ground);
    }
}

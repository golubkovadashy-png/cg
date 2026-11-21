package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;

public class Pine implements Drawable {
    private double x;
    private double y;
    private double height;

    public Pine(double x, double y, double height) {
        this.x = x;
        this.y = y;
        this.height = height;
    }

    @Override
    public void draw(Graphics2D g) {
        int px = (int) x;
        int py = (int) y;
        int h = (int) height;

        // Ствол
        g.setColor(new Color(65, 45, 35));
        g.fillRect(px - 5, py - h / 4, 10, h / 4);

        // Нижняя часть кроны
        g.setColor(new Color(20, 55, 45));
        Polygon bottom = new Polygon();
        bottom.addPoint(px, py - h);
        bottom.addPoint(px - h / 3, py - h / 5);
        bottom.addPoint(px + h / 3, py - h / 5);
        g.fillPolygon(bottom);

        // Средняя часть
        g.setColor(new Color(25, 65, 50));
        Polygon middle = new Polygon();
        middle.addPoint(px, py - h);
        middle.addPoint(px - h / 4, py - h / 2);
        middle.addPoint(px + h / 4, py - h / 2);
        g.fillPolygon(middle);

        // Верхняя часть
        g.setColor(new Color(30, 75, 55));
        Polygon top = new Polygon();
        top.addPoint(px, py - h);
        top.addPoint(px - h / 6, py - h * 2 / 3);
        top.addPoint(px + h / 6, py - h * 2 / 3);
        g.fillPolygon(top);
    }
}

package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.ScreenConverter;

public class Pine implements Drawable {
    private double x;
    private double y;
    private double height;

    public Pine(double x, double y, double height) {
        this.x = x;
        this.y = y;
        this.height = height;
    }

    public double getX() { return x; }

    public double getY() { return y; }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        double px = x;
        double py = y;
        double h = height;

        // Ствол
        g.setColor(new Color(65, 45, 35));
        g.fillRect(sc.x(px - 5), sc.y(py - h / 4), sc.d(10), sc.d(h / 4));

        // Нижняя часть кроны
        g.setColor(new Color(20, 55, 45));
        Polygon bottom = new Polygon();
        bottom.addPoint(sc.x(px), sc.y(py - h));
        bottom.addPoint(sc.x(px - h / 3), sc.y(py - h / 5));
        bottom.addPoint(sc.x(px + h / 3), sc.y(py - h / 5));
        g.fillPolygon(bottom);

        // Средняя часть
        g.setColor(new Color(25, 65, 50));
        Polygon middle = new Polygon();
        middle.addPoint(sc.x(px), sc.y(py - h));
        middle.addPoint(sc.x(px - h / 4), sc.y(py - h / 2));
        middle.addPoint(sc.x(px + h / 4), sc.y(py - h / 2));
        g.fillPolygon(middle);

        // Верхняя часть
        g.setColor(new Color(30, 75, 55));
        Polygon top = new Polygon();
        top.addPoint(sc.x(px), sc.y(py - h));
        top.addPoint(sc.x(px - h / 6), sc.y(py - h * 2 / 3));
        top.addPoint(sc.x(px + h / 6), sc.y(py - h * 2 / 3));
        g.fillPolygon(top);
    }
}

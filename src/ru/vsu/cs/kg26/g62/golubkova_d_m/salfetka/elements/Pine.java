package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import java.awt.*;

public class Pine {
    private int x;
    private int y;
    private int height;

    public Pine(int x, int y, int height) {
        this.x = x;
        this.y = y;
        this.height = height;
    }

    public void draw(Graphics2D g) {
        // Ствол
        g.setColor(new Color(65, 45, 35));
        g.fillRect(x - 5, y - height / 4, 10, height / 4);

        // Нижняя часть кроны
        g.setColor(new Color(20, 55, 45));
        Polygon bottom = new Polygon();
        bottom.addPoint(x, y - height);
        bottom.addPoint(x - height / 3, y - height / 5);
        bottom.addPoint(x + height / 3, y - height / 5);
        g.fillPolygon(bottom);

        // Средняя часть кроны
        g.setColor(new Color(25, 65, 50));
        Polygon middle = new Polygon();
        middle.addPoint(x, y - height);
        middle.addPoint(x - height / 4, y - height / 2);
        middle.addPoint(x + height / 4, y - height / 2);
        g.fillPolygon(middle);

        // Верхняя часть кроны
        g.setColor(new Color(30, 75, 55));
        Polygon top = new Polygon();
        top.addPoint(x, y - height);
        top.addPoint(x - height / 6, y - height * 2 / 3);
        top.addPoint(x + height / 6, y - height * 2 / 3);
        g.fillPolygon(top);
    }
}

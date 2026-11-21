package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;

public class House implements Drawable {
    private int x;
    private int y;
    private int width;
    private int height;

    public House(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics2D g) {
        // Коробка дома
        g.setColor(new Color(105, 70, 50));
        g.fillRect(x, y, width, height);

        // Крыша
        g.setColor(new Color(60, 45, 45));
        Polygon roof = new Polygon();
        roof.addPoint(x - 20, y);
        roof.addPoint(x + width / 2, y - 70);
        roof.addPoint(x + width + 20, y);
        g.fillPolygon(roof);

        // Дверь
        g.setColor(new Color(65, 45, 35));
        g.fillRect(x + width / 2 - 20, y + height / 2,
                40, height / 2);

        drawWindow(g, x + 20, y + 30, 40, 40);
        drawWindow(g, x + width - 60, y + 30, 40, 40);

        // Ручка
        g.setColor(new Color(220, 180, 90));
        g.fillOval(x + width / 2 + 10,
                y + height * 3 / 4, 6, 6);
    }

    private void drawWindow(Graphics2D g, int x, int y, int width, int height) {
        g.setColor(new Color(255, 210, 100));
        g.fillRect(x, y, width, height);

        g.setColor(new Color(70, 45, 35));
        Stroke oldStroke = g.getStroke();
        g.setStroke(new BasicStroke(3));

        g.drawRect(x, y, width, height);
        g.drawLine(x + width / 2, y,
                x + width / 2, y + height);
        g.drawLine(x, y + height / 2,
                x + width, y + height / 2);

        g.setStroke(oldStroke);
    }
}

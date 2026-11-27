package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;

public class House implements Drawable {
    private final int x;
    private final int y;
    private final int width;
    private final int height;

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
        roof.addPoint(x - 25, y);
        roof.addPoint(x + width / 2, y - 80);
        roof.addPoint(x + width + 25, y);
        g.fillPolygon(roof);

        int windowWidth = 44;
        int windowHeight = 38;
        int windowY = y + 28;

        // Окна разнесены дальше друг от друга благодаря более широкому дому.
        drawWindow(g, x + 25, windowY, windowWidth, windowHeight);
        drawWindow(g, x + width - 25 - windowWidth, windowY,
                windowWidth, windowHeight);

        // Дверь стала выше и больше не прижата к окнам.
        int doorWidth = 46;
        int doorHeight = 96;
        int doorX = x + width / 2 - doorWidth / 2;
        int doorY = y + height - doorHeight;

        g.setColor(new Color(65, 45, 35));
        g.fillRect(doorX, doorY, doorWidth, doorHeight);

        // Ручка
        g.setColor(new Color(220, 180, 90));
        g.fillOval(
                doorX + doorWidth - 12,
                doorY + doorHeight / 2,
                6,
                6
        );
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

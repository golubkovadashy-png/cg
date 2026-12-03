package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.ScreenConverter;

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
    public void draw(Graphics2D g, ScreenConverter sc) {
        // Коробка дома
        g.setColor(new Color(105, 70, 50));
        g.fillRect(sc.x(x), sc.y(y), sc.d(width), sc.d(height));

        // Крыша
        g.setColor(new Color(60, 45, 45));
        Polygon roof = new Polygon();
        roof.addPoint(sc.x(x - width / 10), sc.y(y));
        roof.addPoint(sc.x(x + width / 2), sc.y(y - height * 8 / 13));
        roof.addPoint(sc.x(x + width + width / 10), sc.y(y));
        g.fillPolygon(roof);

        int windowWidth = width * 44 / 250;
        int windowHeight = height * 38 / 130;
        int windowY = y + height * 28 / 130;

        // Окна разнесены дальше друг от друга благодаря более широкому дому.
        drawWindow(g, sc, x + width / 10, windowY, windowWidth, windowHeight);
        drawWindow(g, sc, x + width - width / 10 - windowWidth, windowY,
                windowWidth, windowHeight);

        // Дверь стала выше и больше не прижата к окнам.
        int doorWidth = width * 46 / 250;
        int doorHeight = height * 96 / 130;
        int doorX = x + width / 2 - doorWidth / 2;
        int doorY = y + height - doorHeight;

        g.setColor(new Color(65, 45, 35));
        g.fillRect(sc.x(doorX), sc.y(doorY), sc.d(doorWidth), sc.d(doorHeight));

        // Ручка
        g.setColor(new Color(220, 180, 90));
        int handleSize = Math.max(1, width * 6 / 250);
        int handleX = doorX + doorWidth - Math.max(2, doorWidth * 12 / 46);
        g.fillOval(sc.x(handleX), sc.y(doorY + doorHeight / 2),
                sc.d(handleSize), sc.d(handleSize));
    }

    private void drawWindow(Graphics2D g, ScreenConverter sc, int x, int y, int width, int height) {
        g.setColor(new Color(255, 210, 100));
        g.fillRect(sc.x(x), sc.y(y), sc.d(width), sc.d(height));

        g.setColor(new Color(70, 45, 35));
        Stroke oldStroke = g.getStroke();
        g.setStroke(new BasicStroke(Math.max(0.5f, sc.d(3))));

        g.drawRect(sc.x(x), sc.y(y), sc.d(width), sc.d(height));
        g.drawLine(sc.x(x + width / 2), sc.y(y), sc.x(x + width / 2), sc.y(y + height));
        g.drawLine(sc.x(x), sc.y(y + height / 2), sc.x(x + width), sc.y(y + height / 2));

        g.setStroke(oldStroke);
    }
}

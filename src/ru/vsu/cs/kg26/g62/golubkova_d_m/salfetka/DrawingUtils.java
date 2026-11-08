package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import java.awt.*;

public class DrawingUtils {

    public static void drawSky(Graphics2D g, int width, int height) {
        GradientPaint skyColor = new GradientPaint(
                0, 0, new Color(50, 55, 110),
                0, height / 2, new Color(245, 150, 105)
        );
        g.setPaint(skyColor);
        g.fillRect(0, 0, width, height / 2);
    }

    public static void drawSun(Graphics2D g, int x, int y, int r, int glow) {
        g.setColor(new Color(255, 190, 100));
        g.fillOval(x - r - glow, y - r - glow,
                (r + glow) * 2, (r + glow) * 2);

        g.setColor(new Color(255, 225, 130));
        g.fillOval(x - r, y - r, r * 2, r * 2);
    }

    public static void drawCloud(Graphics2D g, int x, int y, int size) {
        g.setColor(new Color(225, 180, 175));

        g.fillOval(x - size / 2, y,
                size * 2 / 3, size / 4);

        g.fillOval(x - size / 4, y - size / 8,
                size / 2, size / 3);

        g.fillOval(x, y,
                size * 2 / 3, size / 4);
    }

    public static void drawMountain(Graphics2D g, int x, int y,
                                    int width, int height, Color color) {
        g.setColor(color);

        Polygon mountain = new Polygon();
        mountain.addPoint(x, y);
        mountain.addPoint(x + width / 2, y - height);
        mountain.addPoint(x + width, y);

        g.fillPolygon(mountain);
    }

    public static void drawLake(Graphics2D g, int width, int height) {
        GradientPaint water = new GradientPaint(
                0, height / 2, new Color(75, 95, 125),
                0, height, new Color(30, 50, 70)
        );
        g.setPaint(water);
        g.fillRect(0, height / 2, width, height / 2);
    }

    public static void drawSunReflection(Graphics2D g, int x, int height) {
        g.setColor(new Color(235, 175, 105));

        g.drawLine(x - 18, height / 2 + 25, x + 20, height / 2 + 25);
        g.drawLine(x - 28, height / 2 + 42, x + 25, height / 2 + 42);
        g.drawLine(x - 21, height / 2 + 61, x + 31, height / 2 + 61);
        g.drawLine(x - 37, height / 2 + 80, x + 28, height / 2 + 80);
        g.drawLine(x - 31, height / 2 + 102, x + 43, height / 2 + 102);
        g.drawLine(x - 48, height / 2 + 123, x + 36, height / 2 + 123);
        g.drawLine(x - 39, height / 2 + 146, x + 50, height / 2 + 146);
        g.drawLine(x - 55, height / 2 + 168, x + 44, height / 2 + 168);
    }

    public static void drawGround(Graphics2D g, int width, int height) {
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

    public static void drawHouse(Graphics2D g, int x, int y,
                                 int width, int height) {
        g.setColor(new Color(105, 70, 50));
        g.fillRect(x, y, width, height);

        g.setColor(new Color(60, 45, 45));
        Polygon roof = new Polygon();
        roof.addPoint(x - 20, y);
        roof.addPoint(x + width / 2, y - 70);
        roof.addPoint(x + width + 20, y);
        g.fillPolygon(roof);

        g.setColor(new Color(65, 45, 35));
        g.fillRect(x + width / 2 - 20, y + height / 2,
                40, height / 2);

        drawWindow(g, x + 20, y + 30, 40, 40);
        drawWindow(g, x + width - 60, y + 30, 40, 40);

        g.setColor(new Color(220, 180, 90));
        g.fillOval(x + width / 2 + 10,
                y + height * 3 / 4, 6, 6);
    }

    private static void drawWindow(Graphics2D g, int x, int y,
                                   int width, int height) {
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

    public static void drawPine(Graphics2D g, int x, int y, int height) {
        g.setColor(new Color(65, 45, 35));
        g.fillRect(x - 5, y - height / 4, 10, height / 4);

        g.setColor(new Color(20, 55, 45));
        Polygon bottom = new Polygon();
        bottom.addPoint(x, y - height);
        bottom.addPoint(x - height / 3, y - height / 5);
        bottom.addPoint(x + height / 3, y - height / 5);
        g.fillPolygon(bottom);

        g.setColor(new Color(25, 65, 50));
        Polygon middle = new Polygon();
        middle.addPoint(x, y - height);
        middle.addPoint(x - height / 4, y - height / 2);
        middle.addPoint(x + height / 4, y - height / 2);
        g.fillPolygon(middle);

        g.setColor(new Color(30, 75, 55));
        Polygon top = new Polygon();
        top.addPoint(x, y - height);
        top.addPoint(x - height / 6, y - height * 2 / 3);
        top.addPoint(x + height / 6, y - height * 2 / 3);
        g.fillPolygon(top);
    }
}

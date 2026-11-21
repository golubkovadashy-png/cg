package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;

public class Boat implements Drawable, Updatable {
    private double x;
    private double y;
    private int size;
    private double speed;
    private int worldWidth;
    private double time;

    public Boat(double x, double y, int size, double speed, int worldWidth) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
        this.worldWidth = worldWidth;
        this.time = 0;
    }

    @Override
    public void update(double dt) {
        time += dt;
        x += speed * dt;

        if (x > worldWidth + size) {
            x = -size;
        }
    }

    @Override
    public void draw(Graphics2D g) {
        int bx = (int) x;
        int by = (int) (y + Math.sin(time * 2) * 3);

        // Корпус лодки
        g.setColor(new Color(95, 55, 35));
        Polygon body = new Polygon();
        body.addPoint(bx - size / 2, by);
        body.addPoint(bx + size / 2, by);
        body.addPoint(bx + size / 3, by + size / 4);
        body.addPoint(bx - size / 3, by + size / 4);
        g.fillPolygon(body);

        // Мачта
        g.setColor(new Color(65, 45, 35));
        g.drawLine(bx, by, bx, by - size);

        // Парус
        g.setColor(new Color(235, 220, 185));
        Polygon sail = new Polygon();
        sail.addPoint(bx, by - size + 5);
        sail.addPoint(bx, by - 8);
        sail.addPoint(bx + size / 2, by - 15);
        g.fillPolygon(sail);
    }
}

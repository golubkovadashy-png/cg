package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.ScreenConverter;

public class Boat implements Drawable, Updatable {
    private double x;
    private final double y;
    private final int size;
    private final double speed;
    private final int worldWidth;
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

        // Для лодок, плывущих вправо.
        if (speed > 0 && x > worldWidth + size) {
            x = -size;
        }

        // Для лодок, плывущих влево.
        if (speed < 0 && x < -size) {
            x = worldWidth + size;
        }
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        double bx = x;
        double by = y + Math.sin(time * 2) * 3;
        int direction = speed >= 0 ? 1 : -1;

        // Корпус лодки
        g.setColor(new Color(95, 55, 35));
        Polygon body = new Polygon();
        body.addPoint(sc.x(bx - size / 2), sc.y(by));
        body.addPoint(sc.x(bx + size / 2), sc.y(by));
        body.addPoint(sc.x(bx + size / 3), sc.y(by + size / 4));
        body.addPoint(sc.x(bx - size / 3), sc.y(by + size / 4));
        g.fillPolygon(body);

        Stroke oldStroke = g.getStroke();
        g.setStroke(new BasicStroke(Math.max(0.5f, sc.d(1))));

        // Мачта
        g.setColor(new Color(65, 45, 35));
        g.drawLine(sc.x(bx), sc.y(by), sc.x(bx), sc.y(by - size));

        // Парус направлен в сторону движения лодки
        g.setColor(new Color(235, 220, 185));
        Polygon sail = new Polygon();
        sail.addPoint(sc.x(bx), sc.y(by - size + 5));
        sail.addPoint(sc.x(bx), sc.y(by - 8));
        sail.addPoint(sc.x(bx + direction * size / 2), sc.y(by - 15));
        g.fillPolygon(sail);
        g.setStroke(oldStroke);
    }
}

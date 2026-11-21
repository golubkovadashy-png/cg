package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;

public class Cloud implements Drawable, Updatable {
    private double x;
    private double y;
    private int size;
    private double speed;
    private int worldWidth;

    public Cloud(double x, double y, int size, double speed, int worldWidth) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
        this.worldWidth = worldWidth;
    }

    @Override
    public void draw(Graphics2D g) {
        int cx = (int) x;
        int cy = (int) y;

        g.setColor(new Color(225, 180, 175));

        // Левая часть
        g.fillOval(cx - size / 2, cy,
                size * 2 / 3, size / 4);

        // Центральная верхняя часть
        g.fillOval(cx - size / 4, cy - size / 8,
                size / 2, size / 3);

        // Правая часть
        g.fillOval(cx, cy,
                size * 2 / 3, size / 4);
    }

    @Override
    public void update(double dt) {
        x += speed * dt;

        // Облако вышло справа — возвращаем его слева.
        if (x > worldWidth + size) {
            x = -size;
        }
    }
}

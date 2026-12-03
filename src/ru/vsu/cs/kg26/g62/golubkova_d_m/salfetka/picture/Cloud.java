package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.ScreenConverter;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Cloud implements Drawable, Updatable {
    private static class OvalPart {
        private final int dx;
        private final int dy;
        private final int width;
        private final int height;

        public OvalPart(int dx, int dy, int width, int height) {
            this.dx = dx;
            this.dy = dy;
            this.width = width;
            this.height = height;
        }
    }

    private double x;
    private double y;
    private final int size;
    private final double speed;

    private final List<OvalPart> parts = new ArrayList<>();
    private final Random rnd = new Random();

    public Cloud(double x, double y, int size, double speed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;

        generateShape();
    }

    // Облако состоит из случайного количества случайных овалов.
    // Все дополнительные овалы находятся рядом с центральным,
    // поэтому визуально они образуют одно целое облако.
    private void generateShape() {
        parts.clear();

        int amount = 5 + rnd.nextInt(4); // от 5 до 8 овалов

        int centerWidth = (int) (size * (0.70 + rnd.nextDouble() * 0.20));
        int centerHeight = (int) (size * (0.28 + rnd.nextDouble() * 0.12));

        parts.add(new OvalPart(
                -centerWidth / 2,
                -centerHeight / 2,
                centerWidth,
                centerHeight
        ));

        for (int i = 1; i < amount; i++) {
            int w = (int) (size * (0.38 + rnd.nextDouble() * 0.28));
            int h = (int) (size * (0.22 + rnd.nextDouble() * 0.18));

            int centerDx = (int) ((rnd.nextDouble() * 2 - 1) * centerWidth * 0.35);
            int centerDy = (int) ((rnd.nextDouble() * 2 - 1) * centerHeight * 0.35);

            parts.add(new OvalPart(
                    centerDx - w / 2,
                    centerDy - h / 2,
                    w,
                    h
            ));
        }
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        double cx = x;
        double cy = y;

        g.setColor(new Color(225, 180, 175));

        for (OvalPart part : parts) {
            g.fillOval(sc.x(cx + part.dx), sc.y(cy + part.dy), sc.d(part.width), sc.d(part.height));
        }
    }

    public boolean isOutside(double worldWidth) {
        // Все овалы уже вышли за правую границу.
        for (OvalPart part : parts) {
            if (x + part.dx < worldWidth) return false;
        }
        return true;
    }

    @Override
    public void update(double dt) {
        x += speed * dt;
    }
}

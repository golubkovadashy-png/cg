package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.ScreenConverter;

public class Lake implements Drawable {
    private final int width;
    private final int height;

    public Lake(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        int top = sc.y(height / 2.0);
        int bottom = sc.y(height);
        if (bottom <= top) return;
        GradientPaint paint = new GradientPaint(0, top, new Color(75, 95, 125),
                0, bottom, new Color(30, 50, 70));
        g.setPaint(paint);
        g.fillRect(sc.x(0), top, sc.x(width) - sc.x(0), bottom - top);
    }
}

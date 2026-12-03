package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.ScreenConverter;

public class Sun implements Drawable {
    private double x;
    private double y;
    private int r;
    private int glow;

    public Sun(double x, double y, int r, int glow) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.glow = glow;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        int cx = (int) x;
        int cy = (int) y;

        g.setColor(new Color(255, 190, 100));
        g.fillOval(sc.x(cx - r - glow), sc.y(cy - r - glow), sc.d((r + glow) * 2), sc.d((r + glow) * 2));

        g.setColor(new Color(255, 225, 130));
        g.fillOval(sc.x(cx - r), sc.y(cy - r), sc.d(r * 2), sc.d(r * 2));
    }
}

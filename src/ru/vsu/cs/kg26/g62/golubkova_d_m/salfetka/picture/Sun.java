package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;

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
    public void draw(Graphics2D g) {
        int cx = (int) x;
        int cy = (int) y;

        g.setColor(new Color(255, 190, 100));
        g.fillOval(cx - r - glow, cy - r - glow,
                (r + glow) * 2, (r + glow) * 2);

        g.setColor(new Color(255, 225, 130));
        g.fillOval(cx - r, cy - r, r * 2, r * 2);
    }
}

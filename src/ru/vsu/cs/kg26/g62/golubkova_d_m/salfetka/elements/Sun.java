package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import java.awt.*;

public class Sun {
    private int x;
    private int y;
    private int r;
    private int glow;

    public Sun(int x, int y, int r, int glow) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.glow = glow;
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(255, 190, 100));
        g.fillOval(
                x - r - glow,
                y - r - glow,
                (r + glow) * 2,
                (r + glow) * 2
        );

        g.setColor(new Color(255, 225, 130));
        g.fillOval(x - r, y - r, r * 2, r * 2);
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

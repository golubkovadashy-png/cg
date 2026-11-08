package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.DrawingUtils;
import java.awt.*;

public class Sun {
    private int x;
    private int y;
    private final int r;
    private final int glow;

    public Sun(int x, int y, int r, int glow) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.glow = glow;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics2D g) {
        DrawingUtils.drawSun(g, x, y, r, glow);
    }
}

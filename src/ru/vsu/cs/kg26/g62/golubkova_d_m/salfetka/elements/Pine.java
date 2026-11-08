package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.DrawingUtils;
import java.awt.*;

public class Pine {
    private int x;
    private int y;
    private final int height;

    public Pine(int x, int y, int height) {
        this.x = x;
        this.y = y;
        this.height = height;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics2D g) {
        DrawingUtils.drawPine(g, x, y, height);
    }
}

package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.DrawingUtils;
import java.awt.*;

public class Mountain {
    private int x;
    private int y;
    private int width;
    private final int height;
    private final Color color;

    public Mountain(int x, int y, int width, int height, Color color) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
    }

    public void setBounds(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    public void draw(Graphics2D g) {
        DrawingUtils.drawMountain(g, x, y, width, height, color);
    }
}

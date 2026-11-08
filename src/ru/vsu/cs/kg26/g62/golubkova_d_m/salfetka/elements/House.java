package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.DrawingUtils;
import java.awt.*;

public class House {
    private int x;
    private int y;
    private final int width;
    private final int height;

    public House(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics2D g) {
        DrawingUtils.drawHouse(g, x, y, width, height);
    }
}

package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.DrawingUtils;
import java.awt.*;

public class Cloud {
    private int x;
    private int y;
    private final int size;

    public Cloud(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics2D g) {
        DrawingUtils.drawCloud(g, x, y, size);
    }
}

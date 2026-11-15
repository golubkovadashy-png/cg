package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import java.awt.*;

public class SunReflection {
    private int x;
    private int height;

    public SunReflection(int x, int height) {
        this.x = x;
        this.height = height;
    }

    public void draw(Graphics2D g) {
        g.setColor(new Color(235, 175, 105));

        g.drawLine(x - 18, height / 2 + 25, x + 20, height / 2 + 25);
        g.drawLine(x - 28, height / 2 + 42, x + 25, height / 2 + 42);
        g.drawLine(x - 21, height / 2 + 61, x + 31, height / 2 + 61);
        g.drawLine(x - 37, height / 2 + 80, x + 28, height / 2 + 80);
        g.drawLine(x - 31, height / 2 + 102, x + 43, height / 2 + 102);
        g.drawLine(x - 48, height / 2 + 123, x + 36, height / 2 + 123);
        g.drawLine(x - 39, height / 2 + 146, x + 50, height / 2 + 146);
        g.drawLine(x - 55, height / 2 + 168, x + 44, height / 2 + 168);
    }
}

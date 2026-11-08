package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.DrawingUtils;
import java.awt.*;

public class SunReflection {
    private int x;

    public SunReflection(int x) {
        this.x = x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void draw(Graphics2D g, int height) {
        DrawingUtils.drawSunReflection(g, x, height);
    }
}

package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.ScreenConverter;

public class SunReflection implements Drawable, Updatable {
    private int x;
    private int height;
    private double time;

    public SunReflection(int x, int height) {
        this.x = x;
        this.height = height;
        this.time = 0;
    }

    @Override
    public void update(double dt) {
        time += dt;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        g.setColor(new Color(235, 175, 105));

        Stroke oldStroke = g.getStroke();
        g.setStroke(new BasicStroke(Math.max(0.5f, sc.d(1))));

        // Блики немного смещаются и меняют длину.
        for (int i = 0; i < 8; i++) {
            int y = height / 2 + 25 + i * 21;
            int halfWidth = 20 + i * 5;

            int shift = (int) (Math.sin(time * 2 + i * 0.8) * 6);
            int change = (int) (Math.sin(time * 3 + i) * 5);

            g.drawLine(sc.x(x - halfWidth + shift), sc.y(y), sc.x(x + halfWidth + change + shift), sc.y(y));
        }
        g.setStroke(oldStroke);
    }
}

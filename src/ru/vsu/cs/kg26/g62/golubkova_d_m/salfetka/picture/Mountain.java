package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.ScreenConverter;

public class Mountain implements Drawable {
    private int x;
    private int y;
    private int width;
    private int height;
    private Color color;
    private boolean snow;

    public Mountain(int x, int y, int width, int height, Color color, boolean snow) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.snow = snow;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        g.setColor(color);

        Polygon mountain = new Polygon();
        mountain.addPoint(sc.x(x), sc.y(y));
        mountain.addPoint(sc.x(x + width / 2), sc.y(y - height));
        mountain.addPoint(sc.x(x + width), sc.y(y));
        g.fillPolygon(mountain);

        if (snow) {
            g.setColor(new Color(220, 215, 220));

            Polygon snowTop = new Polygon();
            snowTop.addPoint(sc.x(x + width / 2), sc.y(y - height));
            snowTop.addPoint(sc.x(x + width / 2 - width / 10), sc.y(y - height + height / 4));
            snowTop.addPoint(sc.x(x + width / 2), sc.y(y - height + height / 5));
            snowTop.addPoint(sc.x(x + width / 2 + width / 10), sc.y(y - height + height / 4));

            g.fillPolygon(snowTop);
        }
    }
}

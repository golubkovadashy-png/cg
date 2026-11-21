package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;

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
    public void draw(Graphics2D g) {
        g.setColor(color);

        Polygon mountain = new Polygon();
        mountain.addPoint(x, y);
        mountain.addPoint(x + width / 2, y - height);
        mountain.addPoint(x + width, y);
        g.fillPolygon(mountain);

        if (snow) {
            g.setColor(new Color(220, 215, 220));

            Polygon snowTop = new Polygon();
            snowTop.addPoint(x + width / 2, y - height);
            snowTop.addPoint(x + width / 2 - width / 10,
                    y - height + height / 4);
            snowTop.addPoint(x + width / 2,
                    y - height + height / 5);
            snowTop.addPoint(x + width / 2 + width / 10,
                    y - height + height / 4);

            g.fillPolygon(snowTop);
        }
    }
}

package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.ScreenConverter;

public class Ground implements Drawable {
    private final int width;
    private final int height;

    public Ground(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        g.setColor(new Color(30, 45, 40));
        Polygon ground = new Polygon();
        ground.addPoint(sc.x(0), sc.y(height * 3 / 4.0));
        ground.addPoint(sc.x(width / 5.0), sc.y(height * 7 / 10.0));
        ground.addPoint(sc.x(width * 2 / 5.0), sc.y(height * 4 / 5.0));
        ground.addPoint(sc.x(width * 3 / 5.0), sc.y(height * 3 / 4.0));
        ground.addPoint(sc.x(width), sc.y(height * 4 / 5.0));
        ground.addPoint(sc.x(width), sc.y(height));
        ground.addPoint(sc.x(0), sc.y(height));
        g.fillPolygon(ground);
    }
}

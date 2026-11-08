package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements.*;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private final Sky sky = new Sky();
    private final Lake lake = new Lake();
    private final Ground ground = new Ground();

    private final Sun sun = new Sun(0, 0, 55, 10);
    private final SunReflection sunReflection = new SunReflection(0);

    private final Cloud cloud1 = new Cloud(0, 0, 120);
    private final Cloud cloud2 = new Cloud(0, 0, 90);

    private final Mountain farMountain1 = new Mountain(0, 0, 0, 130,
            new Color(105, 95, 130));
    private final Mountain farMountain2 = new Mountain(0, 0, 0, 170,
            new Color(105, 95, 130));
    private final Mountain farMountain3 = new Mountain(0, 0, 0, 120,
            new Color(105, 95, 130));

    private final Mountain nearMountain1 = new Mountain(0, 0, 0, 90,
            new Color(65, 70, 95));
    private final Mountain nearMountain2 = new Mountain(0, 0, 0, 110,
            new Color(65, 70, 95));

    private final House house = new House(0, 0, 170, 120);

    private final Pine pine1 = new Pine(0, 0, 150);
    private final Pine pine2 = new Pine(0, 0, 110);
    private final Pine pine3 = new Pine(0, 0, 130);

    @Override
    public void paint(Graphics gr) {
        super.paint(gr);

        Graphics2D g = (Graphics2D) gr;

        int width = getWidth();
        int height = getHeight();
        double sunPosition = 0.75;

        // Обновляем координаты объектов относительно размера панели.
        int sunX = (int) (width * sunPosition);
        sun.setPosition(sunX, height / 3);
        sunReflection.setX(sunX);

        cloud1.setPosition(width / 5, height / 6);
        cloud2.setPosition(width * 4 / 9, height / 5);

        farMountain1.setBounds(0, height / 2, width / 3);
        farMountain2.setBounds(width / 3, height / 2, width / 3);
        farMountain3.setBounds(width * 2 / 3, height / 2, width / 3);

        nearMountain1.setBounds(0, height / 2, width / 2);
        nearMountain2.setBounds(width / 2, height / 2, width / 2);

        house.setPosition(width / 5, height * 2 / 3);

        pine1.setPosition(width * 3 / 5, height * 4 / 5);
        pine2.setPosition(width * 4 / 5, height * 4 / 5);
        pine3.setPosition(width * 9 / 10, height * 4 / 5);

        // Рисуем от заднего плана к переднему.
        sky.draw(g, width, height);
        sun.draw(g);

        cloud1.draw(g);
        cloud2.draw(g);

        farMountain1.draw(g);
        farMountain2.draw(g);
        farMountain3.draw(g);

        nearMountain1.draw(g);
        nearMountain2.draw(g);

        lake.draw(g, width, height);
        sunReflection.draw(g, height);

        ground.draw(g, width, height);
        house.draw(g);

        pine1.draw(g);
        pine2.draw(g);
        pine3.draw(g);
    }
}

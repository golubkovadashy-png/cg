package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.elements.*;

import javax.swing.*;
import java.awt.*;

public class DrawPanel extends JPanel {

    private Sky sky;
    private Sun sun;
    private Cloud cloud1;
    private Cloud cloud2;

    private Mountain farMountain1;
    private Mountain farMountain2;
    private Mountain farMountain3;
    private Mountain nearMountain1;
    private Mountain nearMountain2;

    private Lake lake;
    private SunReflection sunReflection;
    private Ground ground;
    private House house;

    private Pine pine1;
    private Pine pine2;
    private Pine pine3;

    public DrawPanel() {
        int width = 900;
        int height = 700;

        setPreferredSize(new Dimension(width, height));

        // Все объекты создаются ОДИН РАЗ в конструкторе.
        sky = new Sky(width, height);
        sun = new Sun(675, 233, 55, 10);

        cloud1 = new Cloud(180, 116, 120);
        cloud2 = new Cloud(400, 140, 90);

        farMountain1 = new Mountain(0, 350, 300, 130,
                new Color(105, 95, 130), true);
        farMountain2 = new Mountain(300, 350, 300, 170,
                new Color(105, 95, 130), true);
        farMountain3 = new Mountain(600, 350, 300, 120,
                new Color(105, 95, 130), true);

        nearMountain1 = new Mountain(0, 350, 450, 90,
                new Color(65, 70, 95), false);
        nearMountain2 = new Mountain(450, 350, 450, 110,
                new Color(65, 70, 95), false);

        lake = new Lake(width, height);
        sunReflection = new SunReflection(675, height);
        ground = new Ground(width, height);

        house = new House(180, 466, 170, 120);

        pine1 = new Pine(540, 560, 150);
        pine2 = new Pine(720, 560, 110);
        pine3 = new Pine(810, 560, 130);
    }

    @Override
    public void paint(Graphics gr) {
        super.paint(gr);
        Graphics2D g = (Graphics2D) gr;

        // Здесь больше нет параметров объектов — только порядок рисования.
        sky.draw(g);
        sun.draw(g);
        cloud1.draw(g);
        cloud2.draw(g);

        farMountain1.draw(g);
        farMountain2.draw(g);
        farMountain3.draw(g);
        nearMountain1.draw(g);
        nearMountain2.draw(g);

        lake.draw(g);
        sunReflection.draw(g);
        ground.draw(g);
        house.draw(g);

        pine1.draw(g);
        pine2.draw(g);
        pine3.draw(g);
    }
}

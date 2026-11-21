package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World implements Drawable, Updatable {
    private int width;
    private int height;

    private final Random rnd = new Random();

    private Sun sun;
    private final List<Cloud> clouds = new ArrayList<>();
    private final List<Pine> forest = new ArrayList<>();

    private Mountain farMountain1;
    private Mountain farMountain2;
    private Mountain farMountain3;
    private Mountain nearMountain1;
    private Mountain nearMountain2;

    private House house;
    private Boat boat;
    private SunReflection sunReflection;

    public World(int width, int height) {
        this.width = width;
        this.height = height;

        initializeStaticObjects();
        reinitialize();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    private void initializeStaticObjects() {
        int horizon = getHeight() / 2;
        int sunX = getWidth() * 3 / 4;

        sun = new Sun(sunX, getHeight() / 3, 55, 10);

        farMountain1 = new Mountain(
                0, horizon, getWidth() / 3, 130,
                new Color(105, 95, 130), true
        );

        farMountain2 = new Mountain(
                getWidth() / 3, horizon, getWidth() / 3, 170,
                new Color(105, 95, 130), true
        );

        farMountain3 = new Mountain(
                getWidth() * 2 / 3, horizon, getWidth() / 3, 120,
                new Color(105, 95, 130), true
        );

        nearMountain1 = new Mountain(
                0, horizon, getWidth() / 2, 90,
                new Color(65, 70, 95), false
        );

        nearMountain2 = new Mountain(
                getWidth() / 2, horizon, getWidth() / 2, 110,
                new Color(65, 70, 95), false
        );

        house = new House(
                getWidth() / 5,
                getHeight() * 2 / 3,
                170,
                120
        );

        sunReflection = new SunReflection(sunX, getHeight());

        boat = new Boat(
                80,
                getHeight() * 13 / 20,
                70,
                35,
                getWidth()
        );
    }

    // Заново создаём случайные облака и лес.
    public void reinitialize() {
        clouds.clear();
        forest.clear();

        generateClouds(
                4,
                30,
                getHeight() / 12,
                getWidth() - 30,
                getHeight() / 4
        );

        generateForest(
                7,
                getWidth() * 3 / 5,
                getHeight() * 4 / 5,
                getWidth() - 25,
                getHeight() * 9 / 10
        );
    }

    // Генерация облаков сделана по той же идее, что у преподавателя:
    // по X они распределены примерно равномерно, но имеют случайное смещение,
    // по Y положение выбирается случайно.
    private void generateClouds(int n, int left, int top, int right, int bottom) {
        double dx = (right - left) / (double) (n + 1);
        int size = (int) (dx / 2);

        for (int i = 0; i < n; i++) {
            double x = left + dx * (i + 1)
                    + (rnd.nextDouble() * 2 - 1) * size / 2.0;

            double y = top
                    + rnd.nextDouble() * (bottom - top);

            double speed = 12 + rnd.nextDouble() * 18;

            clouds.add(new Cloud(
                    x,
                    y,
                    size,
                    speed,
                    getWidth()
            ));
        }
    }

    // Лес генерируется случайно в ограниченной области берега.
    private void generateForest(int n, int left, int top, int right, int bottom) {
        double minH = getHeight() / 10.0;
        double maxH = getHeight() / 5.0;

        for (int i = 0; i < n; i++) {
            double x = left + rnd.nextDouble() * (right - left);
            double y = top + rnd.nextDouble() * (bottom - top);
            double h = minH + rnd.nextDouble() * (maxH - minH);

            forest.add(new Pine(x, y, h));
        }
    }

    @Override
    public void update(double dt) {
        for (Cloud cloud : clouds) {
            cloud.update(dt);
        }

        boat.update(dt);
        sunReflection.update(dt);
    }

    @Override
    public void draw(Graphics2D g) {
        // Рисуем от заднего к переднему.
        drawSky(g);

        sun.draw(g);

        for (Cloud cloud : clouds) {
            cloud.draw(g);
        }

        farMountain1.draw(g);
        farMountain2.draw(g);
        farMountain3.draw(g);

        nearMountain1.draw(g);
        nearMountain2.draw(g);

        drawLake(g);
        sunReflection.draw(g);
        boat.draw(g);

        drawGround(g);
        house.draw(g);

        for (Pine pine : forest) {
            pine.draw(g);
        }
    }

    private void drawSky(Graphics2D g) {
        GradientPaint skyColor = new GradientPaint(
                0, 0, new Color(50, 55, 110),
                0, getHeight() / 2, new Color(245, 150, 105)
        );

        g.setPaint(skyColor);
        g.fillRect(0, 0, getWidth(), getHeight() / 2);
    }

    private void drawLake(Graphics2D g) {
        GradientPaint water = new GradientPaint(
                0, getHeight() / 2, new Color(75, 95, 125),
                0, getHeight(), new Color(30, 50, 70)
        );

        g.setPaint(water);
        g.fillRect(0, getHeight() / 2,
                getWidth(), getHeight() / 2);
    }

    private void drawGround(Graphics2D g) {
        g.setColor(new Color(30, 45, 40));

        Polygon ground = new Polygon();
        ground.addPoint(0, getHeight() * 3 / 4);
        ground.addPoint(getWidth() / 5, getHeight() * 7 / 10);
        ground.addPoint(getWidth() * 2 / 5, getHeight() * 4 / 5);
        ground.addPoint(getWidth() * 3 / 5, getHeight() * 3 / 4);
        ground.addPoint(getWidth(), getHeight() * 4 / 5);
        ground.addPoint(getWidth(), getHeight());
        ground.addPoint(0, getHeight());

        g.fillPolygon(ground);
    }
}

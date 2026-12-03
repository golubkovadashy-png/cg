package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils.*;

public class World implements Drawable, Updatable {
    // Количество объектов. Для изменения сцены достаточно поправить эти числа.
    private static final int CLOUD_COUNT = 4;
    private static final int FAR_MOUNTAIN_COUNT = 5;
    private static final int NEAR_MOUNTAIN_COUNT = 4;
    private static final int BOAT_COUNT = 4;
    private static final int PINE_COUNT = 7;
    private static final int HOUSE_COUNT = 1;

    private static final double PINE_MIN_DISTANCE = 42;
    private static final int FOREST_MAX_ATTEMPTS = 300;

    private final int width;
    private final int height;
    private final Random rnd = new Random();
    private final Sky sky;
    private final Lake lake;
    private final Ground ground;
    private final Sun sun;
    private final SunReflection sunReflection;
    private final SizeInfo cloudArea;
    private final SizeInfo forestArea;
    private final SizeInfo houseArea;
    private final SizeInfo boatArea;

    private final List<Cloud> clouds = new ArrayList<>();
    private final List<Pine> forest = new ArrayList<>();
    private final List<Mountain> farMountains = new ArrayList<>();
    private final List<Mountain> nearMountains = new ArrayList<>();
    private final List<Boat> boats = new ArrayList<>();
    private final List<House> houses = new ArrayList<>();

    public World(int width, int height) {
        this.width = width;
        this.height = height;
        sky = new Sky(width, height);
        lake = new Lake(width, height);
        ground = new Ground(width, height);
        int sunX = width * 3 / 4;
        sun = new Sun(sunX, height / 3, 55, 10);
        sunReflection = new SunReflection(sunX, height);
        cloudArea = SizeInfo.byCorners(30, height / 12.0, width - 30, height / 4.0);
        forestArea = SizeInfo.byCorners(width * 3 / 5.0, height * 4 / 5.0,
                width - 25, height * 9 / 10.0);
        houseArea = SizeInfo.byCorners(35, height * 2 / 3.0, width * 0.55, height * 2 / 3.0 + 130);
        boatArea = SizeInfo.byCorners(width / 2.0, height / 2.0 + 65,
                width - 55, height * 13 / 20.0);
        reinitialize();
    }

    public int getWidth() { return width; }
    public int getHeight() { return height; }

    public void reinitialize() {
        clouds.clear();
        forest.clear();
        farMountains.clear();
        nearMountains.clear();
        boats.clear();
        houses.clear();

        generateClouds(CLOUD_COUNT, cloudArea);
        generateMountains(farMountains, FAR_MOUNTAIN_COUNT, 110, 190,
                new Color(105, 95, 130), true);
        generateMountains(nearMountains, NEAR_MOUNTAIN_COUNT, 75, 135,
                new Color(65, 70, 95), false);
        generateBoats(BOAT_COUNT, boatArea);
        generateHouses(HOUSE_COUNT, houseArea);
        generateForest(PINE_COUNT, forestArea);
    }

    private Cloud createCloud(double x, SizeInfo area, int baseSize) {
        int size = Math.max(12, (int) (baseSize * (0.8 + rnd.nextDouble() * 0.4)));
        double y = area.top() + rnd.nextDouble() * area.height();
        double speed = 12 + rnd.nextDouble() * 18;
        return new Cloud(x, y, size, speed);
    }

    private void generateClouds(int n, SizeInfo area) {
        double dx = area.width() / (n + 1);
        int size = (int) (dx / 2);
        for (int i = 0; i < n; i++) {
            double x = area.left() + dx * (i + 1)
                    + (rnd.nextDouble() * 2 - 1) * size / 2.0;
            clouds.add(createCloud(x, area, size));
        }
    }

    private void generateMountains(List<Mountain> mountains, int n,
                                   int minHeight, int maxHeight, Color color, boolean canHaveSnow) {
        if (n <= 0) return;
        int horizon = height / 2;
        double step = width / (double) n;
        for (int i = 0; i < n; i++) {
            int mountainWidth = (int) (step * (1.35 + rnd.nextDouble() * 0.35));
            int mountainHeight = minHeight + rnd.nextInt(maxHeight - minHeight + 1);
            int x = (int) (i * step - step * 0.20
                    + (rnd.nextDouble() * 2 - 1) * step * 0.06);
            boolean snow = canHaveSnow && rnd.nextDouble() < 0.75;
            mountains.add(new Mountain(x, horizon, mountainWidth, mountainHeight, color, snow));
        }
    }

    private void generateBoats(int n, SizeInfo area) {
        double dx = area.width() / (n + 1);
        for (int i = 0; i < n; i++) {
            double x = area.left() + dx * (i + 1) + (rnd.nextDouble() * 2 - 1) * dx / 5;
            double y = area.top() + rnd.nextDouble() * area.height();
            int size = 48 + rnd.nextInt(23);
            double speed = 16 + rnd.nextDouble() * 18;
            if (i % 2 != 0) speed = -speed;
            boats.add(new Boat(x, y, size, speed, width));
        }
    }

    // Домики размещаются в левой части берега и не накладываются друг на друга.
    private void generateHouses(int n, SizeInfo area) {
        if (n <= 0) return;
        double step = area.width() / n;
        int houseWidth = Math.max(1, Math.min(250, (int) (step * 0.75)));
        int houseHeight = Math.max(1, houseWidth * 130 / 250);
        for (int i = 0; i < n; i++) {
            int x = (int) (area.left() + step * (i + 0.5) - houseWidth / 2.0);
            int y = (int) area.bottom() - houseHeight;
            houses.add(new House(x, y, houseWidth, houseHeight));
        }
    }

    private boolean isFreeForPine(double x, double y) {
        for (Pine pine : forest) {
            double dx = x - pine.getX();
            double dy = y - pine.getY();
            double distance = Math.sqrt(dx * dx + dy * dy);
            if (distance < PINE_MIN_DISTANCE) return false;
        }
        return true;
    }

    private void generateForest(int n, SizeInfo area) {
        double minH = height / 10.0;
        double maxH = height / 5.0;
        int attempts = 0;
        while (forest.size() < n && attempts < FOREST_MAX_ATTEMPTS) {
            attempts++;
            double x = area.left() + rnd.nextDouble() * area.width();
            double y = area.top() + rnd.nextDouble() * area.height();
            if (isFreeForPine(x, y)) {
                double h = minH + rnd.nextDouble() * (maxH - minH);
                forest.add(new Pine(x, y, h));
            }
        }

        // Сначала дальние деревья, затем ближние.
        forest.sort(new Comparator<Pine>() {
            @Override
            public int compare(Pine first, Pine second) {
                return Double.compare(first.getY(), second.getY());
            }
        });
    }

    private void updateClouds(double dt) {
        int baseSize = (int) (cloudArea.width() / (CLOUD_COUNT + 1) / 2);
        for (int i = 0; i < clouds.size(); i++) {
            Cloud cloud = clouds.get(i);
            cloud.update(dt);
            if (cloud.isOutside(width)) {
                // Новая случайная форма, высота и скорость вместо старого облака.
                clouds.set(i, createCloud(-Math.max(20, baseSize * 2), cloudArea, baseSize));
            }
        }
    }

    @Override
    public void update(double dt) {
        updateClouds(dt);
        for (Boat boat : boats) {
            boat.update(dt);
        }
        sunReflection.update(dt);
    }

    public ScreenConverter draw(Graphics2D g, int screenWidth, int screenHeight) {
        ScreenConverter sc = new ScreenConverterSimpleImpl(width, height, screenWidth, screenHeight);
        // Ничто не должно рисоваться на полях за пределами мира.
        Graphics2D scene = (Graphics2D) g.create();
        scene.clipRect(sc.x(0), sc.y(0), sc.x(width) - sc.x(0), sc.y(height) - sc.y(0));
        draw(scene, sc);
        scene.dispose();
        return sc;
    }

    @Override
    public void draw(Graphics2D g, ScreenConverter sc) {
        sky.draw(g, sc);
        sun.draw(g, sc);
        for (Cloud cloud : clouds) cloud.draw(g, sc);
        for (Mountain mountain : farMountains) mountain.draw(g, sc);
        for (Mountain mountain : nearMountains) mountain.draw(g, sc);
        lake.draw(g, sc);
        sunReflection.draw(g, sc);
        for (Boat boat : boats) boat.draw(g, sc);
        ground.draw(g, sc);
        for (House house : houses) house.draw(g, sc);
        for (Pine pine : forest) pine.draw(g, sc);
    }
}

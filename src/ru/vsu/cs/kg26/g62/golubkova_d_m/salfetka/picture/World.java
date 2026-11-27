package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class World implements Drawable, Updatable {
    private final int width;
    private final int height;

    private final Random rnd = new Random();

    private Sun sun;
    private House house;
    private SunReflection sunReflection;

    private final List<Cloud> clouds = new ArrayList<>();
    private final List<Pine> forest = new ArrayList<>();
    private final List<Mountain> farMountains = new ArrayList<>();
    private final List<Mountain> nearMountains = new ArrayList<>();
    private final List<Boat> boats = new ArrayList<>();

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

    // Неподвижные объекты создаём один раз.
    private void initializeStaticObjects() {
        int sunX = getWidth() * 3 / 4;

        sun = new Sun(sunX, getHeight() / 3, 55, 10);

        // Дом стал шире, а его дверь выше и свободнее расположена между окнами.
        house = new House(
                getWidth() / 6,
                getHeight() * 2 / 3,
                250,
                130
        );

        sunReflection = new SunReflection(sunX, getHeight());
    }

    // По клику получаем новую случайную конфигурацию сцены.
    public void reinitialize() {
        clouds.clear();
        forest.clear();
        farMountains.clear();
        nearMountains.clear();
        boats.clear();

        generateClouds(
                4,
                30,
                getHeight() / 12,
                getWidth() - 30,
                getHeight() / 4
        );

        // Случайная конфигурация дальних гор.
        generateMountains(
                farMountains,
                4 + rnd.nextInt(3),
                110,
                190,
                new Color(105, 95, 130),
                true
        );

        // Случайная конфигурация ближних гор.
        generateMountains(
                nearMountains,
                3 + rnd.nextInt(2),
                75,
                135,
                new Color(65, 70, 95),
                false
        );

        generateBoats(
                4,
                getHeight() / 2 + 65,
                getHeight() * 13 / 20
        );

        generateForest(
                7,
                getWidth() * 3 / 5,
                getHeight() * 4 / 5,
                getWidth() - 25,
                getHeight() * 9 / 10
        );
    }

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

    // Генерация случайной цепочки гор. Ширина каждой горы немного больше шага,
    // поэтому соседние горы перекрываются и не оставляют пустых промежутков.
    private void generateMountains(List<Mountain> mountains,
                                   int n,
                                   int minHeight,
                                   int maxHeight,
                                   Color color,
                                   boolean canHaveSnow) {
        int horizon = getHeight() / 2;
        double step = getWidth() / (double) n;

        for (int i = 0; i < n; i++) {
            int mountainWidth = (int) (step * (1.35 + rnd.nextDouble() * 0.35));
            int mountainHeight = minHeight
                    + rnd.nextInt(maxHeight - minHeight + 1);

            int x = (int) (i * step - step * 0.20
                    + (rnd.nextDouble() * 2 - 1) * step * 0.06);

            boolean snow = canHaveSnow && rnd.nextDouble() < 0.75;

            mountains.add(new Mountain(
                    x,
                    horizon,
                    mountainWidth,
                    mountainHeight,
                    color,
                    snow
            ));
        }
    }

    // Создаём несколько лодок. Половина движется вправо, половина — влево.
    private void generateBoats(int n, int top, int bottom) {
        int left = getWidth() / 2;
        int right = getWidth() - 55;
        double dx = (right - left) / (double) (n + 1);

        for (int i = 0; i < n; i++) {
            double x = left + dx * (i + 1)
                    + (rnd.nextDouble() * 2 - 1) * dx / 5;
            double y = top + rnd.nextDouble() * (bottom - top);
            int size = 48 + rnd.nextInt(23);

            double speedValue = 16 + rnd.nextDouble() * 18;
            double speed = (i % 2 == 0) ? speedValue : -speedValue;

            boats.add(new Boat(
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

        for (Boat boat : boats) {
            boat.update(dt);
        }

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

        for (Mountain mountain : farMountains) {
            mountain.draw(g);
        }

        for (Mountain mountain : nearMountains) {
            mountain.draw(g);
        }

        drawLake(g);
        sunReflection.draw(g);

        for (Boat boat : boats) {
            boat.draw(g);
        }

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

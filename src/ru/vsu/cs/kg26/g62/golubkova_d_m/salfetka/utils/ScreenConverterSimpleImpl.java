package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils;

public class ScreenConverterSimpleImpl implements ScreenConverter {
    private final double scaleCoefficient;
    private final double xOffset;
    private final double yOffset;

    public ScreenConverterSimpleImpl(double worldWidth, double worldHeight,
                                     int screenWidth, int screenHeight) {
        double scaleX = screenWidth / worldWidth;
        double scaleY = screenHeight / worldHeight;
        scaleCoefficient = Math.min(scaleX, scaleY);
        xOffset = (screenWidth - worldWidth * scaleCoefficient) / 2;
        yOffset = (screenHeight - worldHeight * scaleCoefficient) / 2;
    }

    @Override
    public int x(double v) {
        return (int) Math.round(xOffset + v * scaleCoefficient);
    }

    @Override
    public int y(double v) {
        return (int) Math.round(yOffset + v * scaleCoefficient);
    }

    @Override
    public int d(double v) {
        return (int) Math.round(v * scaleCoefficient);
    }
}

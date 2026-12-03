package ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.utils;

import ru.vsu.cs.kg26.g62.golubkova_d_m.salfetka.picture.Updatable;
import javax.swing.*;
import java.awt.event.ActionEvent;

public class UpdateManager {
    private final Timer timer;
    private long lastTime;

    public UpdateManager(int delay, Updatable object) {
        timer = new Timer(delay, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                long currentTime = System.nanoTime();
                double dt = (currentTime - lastTime) / 1_000_000_000.0;
                lastTime = currentTime;
                object.update(dt);
            }
        });
    }

    public boolean isRunning() { return timer.isRunning(); }

    public void start() {
        if (!isRunning()) {
            lastTime = System.nanoTime();
            timer.start();
        }
    }

    public void stop() { timer.stop(); }

    public void toggle() {
        if (isRunning()) stop();
        else start();
    }
}

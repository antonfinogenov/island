package com.javarush.island.simulation;

import java.util.concurrent.ThreadFactory;

public class AnimalThreadFactory implements ThreadFactory {

    private int counter = 0;

    @Override
    public Thread newThread(Runnable r) {
        counter++;
        Thread t = new Thread(r, "AnimalThread-" + counter);
        t.setDaemon(false);
        return t;
    }

}

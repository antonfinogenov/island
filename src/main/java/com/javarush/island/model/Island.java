package com.javarush.island.model;

import com.javarush.island.animal.*;
import com.javarush.island.config.InitialConfig;
import com.javarush.island.config.Statistics;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.ThreadLocalRandom;

@Slf4j
public class Island {

    private static Island instance;

    public static Island getInstance() {
        return instance;
    }


    public final int WIDTH = InitialConfig.getIslandWidth();
    public final int HEIGHT = InitialConfig.getIslandHeight();

    private volatile int currentTurn = 0;

   public boolean finish = false;

    public Location[][] locations;

    public Island() {
        instance = this;
        locations = new Location[WIDTH][HEIGHT];
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                locations[x][y] = new Location(x, y);
            }
        }
    }

    public void initIsland() {
        initPlants(InitialConfig.getInitialPlants());
        initAnimals(InitialConfig.getInitialWolf(), Wolf.class);
        initAnimals(InitialConfig.getInitialBoa(), Boa.class);
        initAnimals(InitialConfig.getInitialFox(), Fox.class);
        initAnimals(InitialConfig.getInitialBear(), Bear.class);
        initAnimals(InitialConfig.getInitialEagle(), Eagle.class);
        initAnimals(InitialConfig.getInitialHorse(), Horse.class);
        initAnimals(InitialConfig.getInitialDeer(), Deer.class);
        initAnimals(InitialConfig.getInitialRabbit(), Rabbit.class);
        initAnimals(InitialConfig.getInitialMouse(), Mouse.class);
        initAnimals(InitialConfig.getInitialGoat(), Goat.class);
        initAnimals(InitialConfig.getInitialSheep(), Sheep.class);
        initAnimals(InitialConfig.getInitialBoar(), Boar.class);
        initAnimals(InitialConfig.getInitialBuffalo(), Buffalo.class);
        initAnimals(InitialConfig.getInitialDuck(), Duck.class);
        initAnimals(InitialConfig.getInitialCaterpillar(), Caterpillar.class);
    }

    public void initPlants(int init) {

        int count = 0;

        for (int i = 0; i < init; i++) {

            int x = ThreadLocalRandom.current().nextInt(WIDTH);
            int y = ThreadLocalRandom.current().nextInt(HEIGHT);

            if (locations[x][y].getPlants().size() < InitialConfig.getPlantsPerLocation()) {
                locations[x][y].getPlants().add(new Plant());
                count++;
            }
        }
        log.info("Added plants. Total number: " + count);
    }

    public void initAnimals(int init, Class<? extends Animal> cl) {
        for (int i = 0; i < init; i++) {

            int x = ThreadLocalRandom.current().nextInt(WIDTH);
            int y = ThreadLocalRandom.current().nextInt(HEIGHT);

            try {
                Animal animal = cl.getDeclaredConstructor().newInstance();
                animal.setLocation(locations[x][y]);
                locations[x][y].getAnimals().add(animal);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        log.info("Added animals - " + cl.getName() + ". Total number: " + init);
    }

    public void addAnimal(Animal a, int x, int y) {
        Location oldLocation = a.getLocation();
        Location newLocation = locations[x][y];

        int count = 0;

        for (Animal ch : newLocation.getAnimals()) {
            if (ch.getClass() == a.getClass()) {
                count++;
            }
        }
        if (count >= a.getMaxNumberPerCell()) {
            return;
        }

        if (oldLocation != newLocation) {
            oldLocation.getAnimals().remove(a);
            newLocation.getAnimals().add(a);
            a.setLocation(newLocation);
        }
    }

    public void refresh() {
        int plants = 0;
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                locations[x][y].removeDead();
                plants = plants + locations[x][y].getPlants().size();
            }
        }
        initPlants(200);
        Statistics.setRemainingPlants(plants);
    }

    public void checkFinish() {
        int size = 0;
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                size = size + locations[x][y].getAnimals().size();
            }
        }
        if (size == 0) {
            finish = true;
        }

    }

    public int getCurrentTurn() {
        return currentTurn;
    }

    public void nextTurn() {
        currentTurn++;
    }
}



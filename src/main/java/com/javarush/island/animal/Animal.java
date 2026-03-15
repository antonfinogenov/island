package com.javarush.island.animal;

import com.javarush.island.config.InitialConfig;
import com.javarush.island.model.Island;
import com.javarush.island.model.Location;
import com.javarush.island.simulation.AppNotSync;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;


import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@Data
@NoArgsConstructor
@Slf4j
public abstract class Animal {

    protected Island island;
    private volatile int lastActionTurn = -1;

    protected int weight;
    protected boolean isAlive = true;
    protected int speed;
    protected int maxSatiety;
    protected int maxNumberPerCell;
    protected int currentSatiety;
    protected Location location;
    protected static Map<Class<? extends Animal>, Integer> huntingSuccess;
    protected boolean alreadyReproduced = false;

    public Animal(int weight, int speed, int maxSatiety, int maxNumberPerCell) {
        this.weight = weight;
        this.speed = speed;
        this.maxSatiety = maxSatiety;
        this.maxNumberPerCell = maxNumberPerCell;
        this.currentSatiety = maxSatiety / 2;
    }

    public void runInThread() {
        new Thread(() -> {
            while (isAlive && island != null) {

                while (lastActionTurn >= island.getCurrentTurn()) {
                    try {
                        Thread.sleep(5);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                try {
                    action();
                    checkAlive();
                    lastActionTurn = island.getCurrentTurn();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (location != null) {
                location.getAnimals().remove(this);
            }
        }, getClass().getSimpleName() + "-" + System.identityHashCode(this)).start();
    }

    public void action() {
        this.dropReproduced();
        this.dropSotiety();
        this.move();
        this.eat();
        this.reproduce();
        this.checkAlive();

    }

    public abstract void eat();

    public boolean checkHuntingSuccess(Animal food) {
        boolean result = false;
        try {
            java.lang.reflect.Field field = this.getClass().getDeclaredField("huntingSuccess");
            field.setAccessible(true);

            @SuppressWarnings("unchecked")
            Map<Class<? extends Animal>, Integer> map =
                    (Map<Class<? extends Animal>, Integer>) field.get(null);

            Integer probability = map.get(food.getClass());
            if (probability == null) probability = 0;

            int random = ThreadLocalRandom.current().nextInt(0, 100);
            if (probability >= random) {
                result = true;
            }
        } catch (Exception e) {
            result = false;
        }
        return result;
    }

    public void reproduce() {
        if (!this.isAlive || this.alreadyReproduced) {
            return;
        }

        long sameTypeCount = location.getAnimals().stream()
                .filter(a -> a.getClass() == this.getClass() && a.isAlive)
                .count();

        if (sameTypeCount >= this.maxNumberPerCell) {
            return;
        }
        for (Animal other : location.getAnimals()) {
            if (other == this || other.getClass() != this.getClass() || !other.isAlive || other.alreadyReproduced) continue;
            if (Math.random() < 0.1) {
                try {
                    this.alreadyReproduced = true;
                    Animal baby = this.getClass().getDeclaredConstructor().newInstance();
                    baby.setIsland(this.island);
                    baby.setLocation(this.location);
                    location.getAnimals().add(baby);
                    baby.runInThread();
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void move() {
        if (!this.isAlive) {
            return;
        }
        int x = location.getX();
        int y = location.getY();
        int direction = (int) (Math.random() * 4);
        int distance = this.speed;
        switch (direction) {
            case 0: // вверх
                y = Math.max(0, y - distance);
                break;
            case 1: // вниз
                y = Math.min(InitialConfig.getIslandHeight() - 1, y + distance);
                break;
            case 2: // влево
                x = Math.max(0, x - distance);
                break;
            case 3: // вправо
                x = Math.min(InitialConfig.getIslandWidth() - 1, x + distance);
                break;
        }
        island.getInstance().addAnimal(this, x, y);
    }

    public void checkAlive() {
        if (this.currentSatiety <= 0 && this.maxSatiety != 0) {
            isAlive = false;
        }

    }

    public void dropReproduced(){
        this.alreadyReproduced = false;
    }

public void dropSotiety(){
            int newSotiety = this.currentSatiety - (this.maxSatiety/2);
            if (newSotiety < 0){
                newSotiety = 0;
            }
            this.currentSatiety = newSotiety;
        }
}




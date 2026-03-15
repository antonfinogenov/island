package com.javarush.island.animal;

import com.javarush.island.config.InitialConfig;
import com.javarush.island.model.Island;
import com.javarush.island.model.Location;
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
    private int lastProcessedGeneration = -1;

    protected int weight;
    protected boolean isAlive = true;
    protected int speed;
    protected int maxSatiety;
    protected int maxNumberPerCell;
    protected int currentSatiety;
    protected Location location;
    protected static Map<Class<? extends Animal>, Integer> huntingSuccess;

    public Animal(int weight, int speed, int maxSatiety, int maxNumberPerCell) {
        this.weight = weight;
        this.speed = speed;
        this.maxSatiety = maxSatiety;
        this.maxNumberPerCell = maxNumberPerCell;
        this.currentSatiety = maxSatiety / 2;
    }

//    public void runInThread(Island island) {   // ← передаём остров явно
//        this.island = island;
//        new Thread(this::lifeCycle, getClass().getSimpleName() + "-" + hashCode()).start();
//    }

    public void action(){
        this.move();
        this.eat();
        this.reproduce();
        this.checkAlive();
    }

    public abstract void eat();

    public boolean checkHuntingSuccess(Animal food) {
        boolean result = false;
        int probability = huntingSuccess.get(food.getClass());
        int random = ThreadLocalRandom.current().nextInt(0, 100);
        if (probability >= random) {
            result = true;
        }
        return result;
    }

    public void reproduce() {
        if (!this.isAlive) {
            return;
        }
        for (Animal other : location.getAnimals()) {
            if (other == this || other.getClass() != this.getClass() || !other.isAlive) continue;
            if (Math.random() < 0.3) {
                try {
                    Animal baby = this.getClass().getDeclaredConstructor().newInstance();
                    baby.location = this.location;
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
        island.addAnimal(this, x, y);
    }

    public void checkAlive(){
        if (this.currentSatiety <= 0 && this.maxSatiety != 0){
            isAlive = false;
        }
    }

//    private void lifeCycle() {
//        while (isAlive && island.isSimulationRunning()) {
//
//            // ждём своего хода
//            while (island.getGeneration() == lastProcessedGeneration) {
//                try {
//                    Thread.sleep(30);
//                } catch (InterruptedException e) {
//                    Thread.currentThread().interrupt();
//                    return;
//                }
//            }

}

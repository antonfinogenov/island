package com.javarush.island.animal;

import com.javarush.island.model.Plant;

import java.util.Map;

public abstract class Predator extends Animal {

    protected static Map<Class<? extends Animal>, Integer> huntingSuccess;

    public Predator(int weight, int speed, int maxSatiety, int maxNumberPerCell) {
        super(weight, speed, maxSatiety, maxNumberPerCell);
    }

    public void eat() {
        if (!this.isAlive) {
            return;
        }

        for (Animal food : this.getLocation().getAnimals()) {
            if (this.getLocation().getAnimals().size() < 1) {
                return;
            }
            if (this.currentSatiety >= this.maxSatiety) {
                return;
            }
            if (this.checkHuntingSuccess(food)) {
                this.currentSatiety = this.currentSatiety + food.weight;
                if (this.currentSatiety > this.maxSatiety) {
                    this.currentSatiety = this.maxSatiety;
                    return;
                }
                food.isAlive = false;
            }
        }
    }
}

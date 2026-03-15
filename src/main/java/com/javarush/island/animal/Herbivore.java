package com.javarush.island.animal;


import com.javarush.island.config.InitialConfig;
import com.javarush.island.model.Plant;

public abstract class Herbivore extends Animal {

    public Herbivore(int weight, int speed, int maxSatiety, int maxNumberPerCell) {
        super(weight, speed, maxSatiety, maxNumberPerCell);
    }

    @Override
    public void eat() {
        if (!this.isAlive) return;

        while (this.currentSatiety < this.maxSatiety
                && !this.getLocation().getPlants().isEmpty()) {
            Plant plant = this.getLocation().getPlants().get(0);
            this.getLocation().removePlant();
            this.currentSatiety += plant.getWeight();
            if (this.currentSatiety > this.maxSatiety) {
                this.currentSatiety = this.maxSatiety;
            }
        }
    }
    public void eatPredator() {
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

package com.javarush.island.animal;

import com.javarush.island.model.Plant;

import java.util.Map;

public class Boar extends Herbivore{

    private static Map<Class<? extends Animal>, Integer> huntingSuccess = Map.ofEntries(
            Map.entry(Wolf.class,       0),
            Map.entry(Boa.class,        0),
            Map.entry(Fox.class,        0),
            Map.entry(Eagle.class,      0),
            Map.entry(Horse.class,     0),
            Map.entry(Deer.class,      0),
            Map.entry(Rabbit.class,    0),
            Map.entry(Mouse.class,     50),
            Map.entry(Goat.class,      0),
            Map.entry(Sheep.class,     0),
            Map.entry(Bear.class,      0),
            Map.entry(Buffalo.class,   0),
            Map.entry(Duck.class,      0),
            Map.entry(Caterpillar.class,90),
            Map.entry(Boar.class, 0)
    );

    public Boar(){
        super(40000, 2, 5000, 50);
    }

    @Override
    public void eat() {
        this.eatPredator();
        while (this.currentSatiety < this.maxSatiety) {
            var plantsList = this.getLocation().getPlants();
            if (plantsList.isEmpty()) {
                return;
            }
            int last = plantsList.size() - 1;
            Plant plant = plantsList.get(last);
            this.getLocation().removePlant();
            this.currentSatiety += plant.getWeight();
            if (this.currentSatiety > this.maxSatiety) {
                this.currentSatiety = this.maxSatiety;
            }
        }
    }
}

package com.javarush.island.animal;

import com.javarush.island.model.Plant;

import java.util.Map;

public class Mouse extends Herbivore {

    private static Map<Class<? extends Animal>, Integer> huntingSuccess = Map.ofEntries(
            Map.entry(Wolf.class, 0),
            Map.entry(Boa.class, 0),
            Map.entry(Fox.class, 0),
            Map.entry(Eagle.class, 0),
            Map.entry(Horse.class, 0),
            Map.entry(Deer.class, 0),
            Map.entry(Rabbit.class, 0),
            Map.entry(Bear.class, 0),
            Map.entry(Goat.class, 0),
            Map.entry(Sheep.class, 0),
            Map.entry(Boar.class, 0),
            Map.entry(Buffalo.class, 0),
            Map.entry(Duck.class, 0),
            Map.entry(Caterpillar.class, 90),
            Map.entry(Mouse.class, 0)
    );

    public Mouse() {
        super(5, 1, 1, 500);
    }

    @Override
    public void eat() {
        if (!this.isAlive) return;

        eatPredator();  // оставляем как было (гусеницы)

        var plantsList = this.getLocation().getPlants();
        while (this.currentSatiety < this.maxSatiety && !plantsList.isEmpty()) {
            int last = plantsList.size() - 1;
            Plant plant = plantsList.get(last);


            plant.eatPart(this.maxSatiety - this.currentSatiety);

            if (plant.getWeight() <= 0) {
                this.getLocation().removePlant();
            }

            this.currentSatiety += 1;
            if (this.currentSatiety > this.maxSatiety) {
                this.currentSatiety = this.maxSatiety;
            }
        }
    }
}

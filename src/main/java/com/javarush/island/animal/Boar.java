package com.javarush.island.animal;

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
            if (this.getLocation().getPlants().size() < 1) {
                return;
            }
            int last = this.getLocation().getPlants().size() - 1;
            this.getLocation().getPlants().get(last).eatPart(this.maxSatiety - this.maxSatiety);
            if (this.getLocation().getPlants().get(last).getWeight() <= 0) {
                this.getLocation().removePlant();
                this.currentSatiety = this.maxSatiety;
            }
        }
    }
}

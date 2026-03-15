package com.javarush.island.animal;

import java.util.Map;

public class Wolf extends Predator{

    private static Map<Class<? extends Animal>, Integer> huntingSuccess = Map.ofEntries(
            Map.entry(Bear.class,       0),
            Map.entry(Boa.class,        0),
            Map.entry(Fox.class,        0),
            Map.entry(Eagle.class,      0),
            Map.entry(Horse.class,     10),
            Map.entry(Deer.class,      15),
            Map.entry(Rabbit.class,    60),
            Map.entry(Mouse.class,     80),
            Map.entry(Goat.class,      60),
            Map.entry(Sheep.class,     70),
            Map.entry(Boar.class,      15),
            Map.entry(Buffalo.class,   10),
            Map.entry(Duck.class,      40),
            Map.entry(Caterpillar.class,0),
            Map.entry(Wolf.class, 0)
    );

    public Wolf() {
        super(5000, 3, 800, 30);
    }
}

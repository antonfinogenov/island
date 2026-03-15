package com.javarush.island.animal;

import java.util.Map;

public class Eagle extends Predator{

    private static Map<Class<? extends Animal>, Integer> huntingSuccess = Map.ofEntries(
            Map.entry(Wolf.class,       0),
            Map.entry(Boa.class,        0),
            Map.entry(Fox.class,        10),
            Map.entry(Bear.class,      0),
            Map.entry(Horse.class,     0),
            Map.entry(Deer.class,      0),
            Map.entry(Rabbit.class,    90),
            Map.entry(Mouse.class,     90),
            Map.entry(Goat.class,      0),
            Map.entry(Sheep.class,     0),
            Map.entry(Boar.class,      0),
            Map.entry(Buffalo.class,   0),
            Map.entry(Duck.class,      80),
            Map.entry(Caterpillar.class,0),
            Map.entry(Eagle.class, 0)
    );

    public Eagle(){
        super(600, 3, 100, 20);
    }
}

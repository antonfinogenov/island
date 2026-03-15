package com.javarush.island.animal;

import java.util.Map;

public class Boa extends Predator{

    private static Map<Class<? extends Animal>, Integer> huntingSuccess = Map.ofEntries(
            Map.entry(Wolf.class,       0),
            Map.entry(Fox.class,        15),
            Map.entry(Bear.class,       0),
            Map.entry(Eagle.class,      0),
            Map.entry(Horse.class,     0),
            Map.entry(Deer.class,      0),
            Map.entry(Rabbit.class,    20),
            Map.entry(Mouse.class,     40),
            Map.entry(Goat.class,      0),
            Map.entry(Sheep.class,     0),
            Map.entry(Boar.class,      0),
            Map.entry(Buffalo.class,   0),
            Map.entry(Duck.class,      10),
            Map.entry(Caterpillar.class,0),
            Map.entry(Boa.class, 0)
    );

    public Boa(){
        super(1500, 1, 300, 30 );
    }
}

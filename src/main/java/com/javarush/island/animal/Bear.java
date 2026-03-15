package com.javarush.island.animal;

import java.util.Map;

public class Bear extends Predator{

private static Map<Class<? extends Animal>, Integer> huntingSuccess = Map.ofEntries(
        Map.entry(Wolf.class,       0),
        Map.entry(Boa.class,        80),
        Map.entry(Fox.class,        0),
        Map.entry(Eagle.class,      0),
        Map.entry(Horse.class,     40),
        Map.entry(Deer.class,      80),
        Map.entry(Rabbit.class,    80),
        Map.entry(Mouse.class,     90),
        Map.entry(Goat.class,      70),
        Map.entry(Sheep.class,     70),
        Map.entry(Boar.class,      50),
        Map.entry(Buffalo.class,   20),
        Map.entry(Duck.class,      10),
        Map.entry(Caterpillar.class,0),
        Map.entry(Bear.class, 0)
);

public Bear(){
    super(50000, 2, 8000, 5);
}

}

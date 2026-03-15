package com.javarush.island.config;

import com.javarush.island.animal.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

public class Statistics {

    private static final Map<Class<? extends Animal>, Integer> stats =
            new java.util.concurrent.ConcurrentHashMap<>(Map.ofEntries(
            Map.entry(Wolf.class,       0),
            Map.entry(Boa.class,        0),
            Map.entry(Fox.class,        0),
            Map.entry(Eagle.class,      0),
            Map.entry(Horse.class,     0),
            Map.entry(Deer.class,      0),
            Map.entry(Rabbit.class,    0),
            Map.entry(Mouse.class,     0),
            Map.entry(Goat.class,      0),
            Map.entry(Sheep.class,     0),
            Map.entry(Bear.class,      0),
            Map.entry(Buffalo.class,   0),
            Map.entry(Boar.class,      0),
            Map.entry(Caterpillar.class,0),
            Map.entry(Duck.class, 0)
    ));

    @Getter @Setter
    private static int remainingPlants = 0;

    public static void printStatistics(){
        System.out.println("Plants remaining: " + remainingPlants);
        for (Map.Entry<Class<? extends Animal>, Integer> e : stats.entrySet()){
            System.out.println("Animal " + e.getKey().getSimpleName() + ". Total number: " + e.getValue());
    }
}
    public static void addAnimal(Class<? extends Animal> cl) {
        stats.put(cl, stats.get(cl) + 1);
    }

    public static void drop(){
        remainingPlants = 0;
        for (Map.Entry<Class<? extends Animal>, Integer> e : stats.entrySet()){
            e.setValue(0);
        }
    }
}

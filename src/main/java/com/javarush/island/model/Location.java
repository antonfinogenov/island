package com.javarush.island.model;

import com.javarush.island.animal.Animal;
import com.javarush.island.config.Statistics;
import lombok.Data;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Data
public class Location {

    private final List<Animal> animals = new CopyOnWriteArrayList<>();
    private final List<Plant> plants = new CopyOnWriteArrayList<>();


    private final int x;
    private final int y;

    public Location(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void removePlant() {
        if (!plants.isEmpty()){
        plants.remove(plants.size() - 1);}
    }

    public void removeDead(){
        for (Animal animal : animals){
            if (!animal.isAlive()){
                animals.remove(animal);
            }
            else {
                animal.setCurrentSatiety((int)(animal.getCurrentSatiety() * 0.7));
                Statistics.addAnimal(animal.getClass());
            }
        }
    }
}

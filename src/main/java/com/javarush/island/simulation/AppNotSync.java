package com.javarush.island.simulation;

import com.javarush.island.animal.Animal;
import com.javarush.island.config.Statistics;
import com.javarush.island.model.Island;

public class AppNotSync {

    public static void main(String[] args) {
        Island island = new Island();
        island.initIsland();


        for (int i = 0; i < 20; i++) {
            Statistics.drop();

            for (int x = 0; x < island.WIDTH; x++) {
                for (int y = 0; y < island.HEIGHT; y++) {
                    for (Animal a : island.locations[x][y].getAnimals()){
                        a.action();
                    }
                }
            }
            island.refresh();
            Statistics.printStatistics();
        }
    }

}

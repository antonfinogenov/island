package com.javarush.island.simulation;

import com.javarush.island.animal.Animal;
import com.javarush.island.config.InitialConfig;
import com.javarush.island.config.Statistics;
import com.javarush.island.model.Island;
import com.javarush.island.model.Location;
import lombok.extern.slf4j.Slf4j;

public class App {

    public static void main(String[] args) throws InterruptedException {

        Island island = new Island();
        island.initIsland();

        for (int x = 0; x < island.WIDTH; x++) {
            for (int y = 0; y < island.HEIGHT; y++) {
                for (Animal a : island.locations[x][y].getAnimals()) {
                    a.setIsland(island);
                    a.runInThread();
                }
            }
        }

        int turn = 0;
        while (!island.finish && turn < 100) {
            Thread.sleep(650);
            island.refresh();
            island.checkFinish();
            Statistics.printStatistics();

            island.nextTurn();
            Statistics.drop();
            turn++;
        }

        System.out.println("Симуляция закончена");
    }
}



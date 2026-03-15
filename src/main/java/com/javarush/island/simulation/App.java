package com.javarush.island.simulation;

import com.javarush.island.model.Island;
import lombok.extern.slf4j.Slf4j;

public class App {

    public static void main(String[] args) {

        Island island = new Island();
        island.initIsland();
    }
}

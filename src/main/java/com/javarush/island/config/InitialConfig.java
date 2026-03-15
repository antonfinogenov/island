package com.javarush.island.config;

import com.javarush.island.animal.Boar;
import lombok.Data;
import lombok.Getter;

@Getter
public class InitialConfig {

    @Getter private static int initialBear = 2;
    @Getter private static int initialBoa = 5;
    @Getter private static int initialBoar = 5;
    @Getter private static int initialBuffalo = 5;
    @Getter private static int initialCaterpillar = 50;
    @Getter private static int initialDeer = 10;
    @Getter private static int initialDuck = 40;
    @Getter private static int initialEagle = 10;
    @Getter private static int initialFox = 10;
    @Getter private static int initialGoat = 40;
    @Getter private static int initialHorse = 20;
    @Getter private static int initialMouse = 100;
    @Getter  private static int initialRabbit = 50;
    @Getter private static int initialSheep = 20;
    @Getter private static int initialWolf = 10;


    @Getter private static int initialPlants = 100;
    @Getter private static int plantsPerLocation = 200;

    @Getter private static int islandWidth = 20;
    @Getter private static int islandHeight = 20;

}

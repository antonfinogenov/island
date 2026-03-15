package com.javarush.island.config;

import com.javarush.island.animal.Boar;
import lombok.Data;
import lombok.Getter;

@Getter
public class InitialConfig {

    @Getter private static int initialBear = 10;
    @Getter private static int initialBoa = 10;
    @Getter private static int initialBoar = 10;
    @Getter private static int initialBuffalo = 40;
    @Getter private static int initialCaterpillar = 25;
    @Getter private static int initialDeer = 40;
    @Getter private static int initialDuck = 40;
    @Getter private static int initialEagle = 40;
    @Getter private static int initialFox = 20;
    @Getter private static int initialGoat = 20;
    @Getter private static int initialHorse = 40;
    @Getter private static int initialMouse = 20;
    @Getter  private static int initialRabbit = 40;
    @Getter private static int initialSheep = 40;
    @Getter private static int initialWolf = 20;


    @Getter private static int initialPlants = 500;
    @Getter private static int plantsPerLocation = 500;

    @Getter private static int islandWidth = 10;
    @Getter private static int islandHeight = 10;

}

package com.javarush.island.simulation;



public class Simulation {

    private volatile int generation = 0;           // номер текущего хода
    private volatile boolean simulationRunning = true;


    public int getGeneration() {
        return generation;
    }

    public boolean isSimulationRunning() {
        return simulationRunning;
    }

    public void nextGeneration() {
        generation++;
    }

    public void stopSimulation() {
        simulationRunning = false;
    }

}

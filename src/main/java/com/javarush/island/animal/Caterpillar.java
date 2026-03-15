package com.javarush.island.animal;

public class Caterpillar extends Herbivore{

    public Caterpillar(){
        super(1, 1, 0, 1000);
    }

    @Override
    public void eat(){

            if (this.getLocation().getPlants().isEmpty()) {
                this.isAlive = false;
                return;
            }
        int last = this.getLocation().getPlants().size() - 1;
            this.getLocation().getPlants().get(last).eatPart(this.weight);
            if (this.getLocation().getPlants().get(last).getWeight() <= 0) {
                this.getLocation().removePlant();
            }
        }

    //Check how to die or be alive


}

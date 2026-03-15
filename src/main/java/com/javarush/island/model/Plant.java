package com.javarush.island.model;

import lombok.Getter;

public class Plant {


  @Getter private int weight = 100;

  public void eatPart(int weight){
      this.weight = this.weight - weight;
  }

}

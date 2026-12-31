package com.deathnote.demo.model;

public class Human {
    private final String name;
    private boolean isAlive = true;

    public Human(String name){
        this.name = name;
    }

    public boolean isAlive(Human target) {
        return target.isAlive == this.isAlive;
    }
    public String getName() {
        return name;
    }
    public void die(){
        this.isAlive = false;
    }
}

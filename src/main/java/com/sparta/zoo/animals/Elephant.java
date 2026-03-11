package com.sparta.zoo.animals;

public class Elephant extends Animal {
    public Elephant(String name) {
        super(name);
    }

    @Override
    public String speak() {
        return "Pawooo!";
    }
}
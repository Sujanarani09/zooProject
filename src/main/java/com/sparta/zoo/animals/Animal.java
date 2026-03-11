package com.sparta.zoo.animals;

public abstract class Animal implements Speakable {
    private String name;
    public Animal(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public abstract String speak();
}


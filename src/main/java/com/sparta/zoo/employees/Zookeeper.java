
package com.sparta.zoo.employees;

import static java.lang.Character.getName;

public class Zookeeper extends Employee {

    public Zookeeper(String name) {
        super(name);
    }
    @Override
    public String speak() {
        return "I'm a zookeeper. Time to care for the animals!";
    }

    public String feedAnimals() {
        return getName() + " is feeding the animals.";
    }

    }




package com.sparta.zoo.employees;

import com.sparta.zoo.animals.Speakable;

public abstract class Employee implements Speakable {

    private String name;


    public Employee(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
}

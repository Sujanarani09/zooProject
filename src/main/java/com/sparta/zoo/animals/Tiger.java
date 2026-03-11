package com.sparta.zoo.animals;

public class Tiger extends Animal {
        public Tiger(String name) {
            super(name);
        }

        @Override
        public String speak() {
            return "Grrr!";
        }
    }


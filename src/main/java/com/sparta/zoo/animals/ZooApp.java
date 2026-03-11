package com.sparta.zoo.animals;
import com.sparta.zoo.employees.*;
import java.util.ArrayList;

public class ZooApp {
    public static void main(String[] args) {

            ArrayList<Speakable> zooThings = new ArrayList<>();

            // Employees
            Zookeeper keeper = new Zookeeper("Benzy");

            // Animals

        Elephant elephant = new Elephant("Rocky");
        Tiger tiger = new Tiger("Lucky");

            // Add all to list

            zooThings.add(elephant);
            zooThings.add(tiger);
            zooThings.add(keeper);

            // Loop and make them speak
            System.out.println("Animal Sounds");
            for (Speakable s : zooThings) {
                System.out.println(s.speak());
            }
        }
    }


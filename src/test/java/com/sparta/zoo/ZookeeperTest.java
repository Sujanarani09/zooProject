package com.sparta.zoo;

import com.sparta.zoo.employees.Zookeeper;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ZookeeperTest {
    @Test
    void speak_returnsZookeeperMessage() {
        Zookeeper z = new Zookeeper("John");
        assertEquals("I'm a zookeeper. Time to care for the animals!", z.speak());
    }
}


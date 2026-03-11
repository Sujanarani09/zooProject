package com.sparta.zoo;
import com.sparta.zoo.animals.Elephant;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ElephantTest {
    @Test
    void speak_returnsPawooo() {
        Elephant e = new Elephant("Rocky");
        assertEquals("Pawooo!", e.speak());
    }
}


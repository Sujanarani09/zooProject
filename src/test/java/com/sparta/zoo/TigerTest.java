package com.sparta.zoo;
import com.sparta.zoo.animals.Tiger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TigerTest {
    @Test
    void speak_returnsGrrr() {
        Tiger t = new Tiger("Stripe");
        assertEquals("Grrr!", t.speak());
    }
}


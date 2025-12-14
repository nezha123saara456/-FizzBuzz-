package game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @Test
    void testFizzBuzz() {
        assertEquals("1", FizzBuzz.de(1));
       assertEquals("Fizz", FizzBuzz.de(3));
        assertEquals("Buzz", FizzBuzz.de(5));
        assertEquals("FizzBuzz", FizzBuzz.de(15));
    }
}

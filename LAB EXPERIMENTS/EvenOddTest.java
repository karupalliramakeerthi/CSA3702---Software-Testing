
package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EvenOddTest {

    @Test
    void testEvenOdd() {

        EvenOdd obj = new EvenOdd();

        assertEquals("Even", obj.checkNumber(10));

        assertEquals("Odd", obj.checkNumber(7));

        assertEquals("Even", obj.checkNumber(0));
    }
}

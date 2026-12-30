
package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MaximumTest {

    @Test
    void testMaximum() {

        Maximum obj = new Maximum();

        assertEquals(30, obj.findMax(10, 20, 30));

        assertEquals(50, obj.findMax(50, 20, 30));

        assertEquals(40, obj.findMax(10, 40, 30));
    }
}

package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompoundInterestTest {

    @Test
    void testCompoundInterest() {
        CompoundInterest obj = new CompoundInterest();

        assertEquals(12100.0, obj.calculateAmount(10000, 10, 2), 0.01);
        assertEquals(2100.0, obj.calculateCI(10000, 10, 2), 0.01);
        assertEquals(5000.0, obj.calculateAmount(5000, 0, 2), 0.01);
        assertEquals(0.0, obj.calculateCI(5000, 0, 2), 0.01);
        assertEquals(1100.0, obj.calculateAmount(1000, 10, 1), 0.01);
        assertEquals(205.0, obj.calculateCI(2000, 5, 2), 0.01);
    }
}
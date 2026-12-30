package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VowelConsonantTest {

    @Test
    void testVowelsAndConsonants() {
        VowelConsonant obj = new VowelConsonant();

        assertEquals(3, obj.countVowels("Hello World"));
        assertEquals(7, obj.countConsonants("Hello World"));

        assertEquals(5, obj.countVowels("AEIOU"));
        assertEquals(0, obj.countConsonants("AEIOU"));

        assertEquals(0, obj.countVowels("BCDFG"));
        assertEquals(5, obj.countConsonants("BCDFG"));

        assertEquals(0, obj.countVowels("12345"));
        assertEquals(0, obj.countConsonants("12345"));

        assertEquals(2, obj.countVowels("Hello"));
        assertEquals(3, obj.countConsonants("Hello"));
    }
}
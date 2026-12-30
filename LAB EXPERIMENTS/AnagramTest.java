
package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AnagramTest {

    @Test
    void testAnagram() {

        Anagram obj = new Anagram();

        assertTrue(obj.checkAnagram("listen", "silent"));

        assertFalse(obj.checkAnagram("hello", "world"));

        assertFalse(obj.checkAnagram("cat", "cats"));
    }
}

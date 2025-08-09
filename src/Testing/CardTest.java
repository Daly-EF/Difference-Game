package Testing;

import Difference.*;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CardTest {


    @Test
    public void testCardConstructor() {
        Card c = new Card(0, 2);
        assertEquals("2", c.getRank());
        assertEquals("♥", c.getSuite());
    }

    @Test
    public void testCompareToMethod() {
        Card small = new Card(3, 0);
        Card large = new Card(6, 1);
        assertTrue(small.compareTo(large) < 0);
        assertEquals(1, small.compareTo(new Card(1,2)));
    }
}
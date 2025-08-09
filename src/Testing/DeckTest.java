package Testing;

import Difference.*;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DeckTest {


    @Test
    public void testDeckSizeEqualTo52() {
        Deck deck = new Deck();
        int count = 0;

        while (true) {
            try {
                Card c = deck.deal();
                assertNotNull(c, "Card should not be null");
                count++;
            } catch(ArrayIndexOutOfBoundsException e) {
                break; // This should be the end of the deck
            }
        }
        assertEquals(52, count, "Deck should contain 52 cards");
    }


    @Test
    public void testDeckReturnsCard() {
        Deck deck = new Deck();
        Card c = deck.deal();
        assertNotNull(c, "Card should not be null");
    }

    @Test
    public void testDeckThrowsAfter52Cards() {
        Deck deck = new Deck();
        for (int i = 0; i < 52; i++) {
            deck.deal(); // Valid deals
        }
        assertThrows(ArrayIndexOutOfBoundsException.class, deck::deal,
                "Should throw exception when dealing beyond 52 cards");
    }
}
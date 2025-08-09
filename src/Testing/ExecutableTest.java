package Testing;
import Difference.*;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExecutableTest {

    Card[] hand = {
            new Card(0,1), //2
            new Card(2,1), //4
            new Card(4,1), //6
            new Card(6,1), //8
            new Card(10,1) //Q
    };

    Card[] handSameRankCards = {
            new Card(5,0), //2
            new Card(5,1), //4
            new Card(5,2), //6
            new Card(5,3), //8
            new Card(5,0)
    };

    Card[] handBothDifferencesEqual = {
            new Card(2, 0), // 4
            new Card(4, 1), // 6
            new Card(2, 2), // 4
            new Card(4, 3), // 6
            new Card(2, 1)  // 4
    };

    @Test // Changed getSmallestDifference from private to public for sake of testing
    public void testGetSmallestDifference() {
        Executable game = new Executable();
        int result = game.getSmallestDifference(hand);
        assertEquals(2, result);
    }

    @Test
    public void testSorting() {

        Executable.sort(hand);

        int[] expectedSortResult = {0, 2, 4, 6, 10};
        for (int i = 0; i < hand.length; i++) {
            assertEquals(expectedSortResult[i], hand[i].getRankValue(),
                    "Card at index " + i + " should have rank " + expectedSortResult[i]);
        }
    }

    // Edge Case Tests

    @Test
    public void testCardsWithSameRank() {

        int smallest = new Executable().getSmallestDifference(handSameRankCards);
        Executable.sort(handSameRankCards);
        int largest = handSameRankCards[4].getRankValue() - handSameRankCards[0].getRankValue();

        assertEquals(0, smallest);
        assertEquals(0, largest);
    }

    @Test
    public void testEqualSmallestZeroAndLargestNonZero() {

        int smallest = new Executable().getSmallestDifference(handBothDifferencesEqual);
        Executable.sort(handBothDifferencesEqual);
        int largest = handBothDifferencesEqual[4].getRankValue() - handBothDifferencesEqual[0].getRankValue();
        int score = largest - smallest;

        assertEquals(0, smallest);
        assertEquals(2, largest);
        assertEquals(2, score);
    }

}
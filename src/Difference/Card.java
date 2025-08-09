package Difference;
import java.util.Random;

public class Card  implements Comparable<Card>{

    private final int RANK, SUIT;
    private static final Random GENERATOR = new Random();

    private static final String[] RANKS = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
    private static final String[] SUITS = {"♣", "♦", "♥", "♠"};
    public Card() {
        RANK = GENERATOR.nextInt(RANKS.length);
        SUIT = GENERATOR.nextInt(SUITS.length);
    }

    public Card(int r, int s) {
        RANK = r;
        SUIT = s;
    }

    public String getRank() {
        return RANKS[RANK];
    }

    public String getSuite(){
        return SUITS[SUIT];
    }

    public int getRankValue() {
        return RANK;
    }
    @Override
    public String toString(){
        return getRank() + getSuite() + " ";
    }

    @Override
    public int compareTo(Card otherCard) {
        if (this.getRankValue() > otherCard.getRankValue()) return 1;
        else if (this.getRankValue() < otherCard.getRankValue()) return -1;
        else return 0;
    }
}
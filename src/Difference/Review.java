package Difference;

public class Review {
    String hand;
    int guessedSmallest;
    int guessedLargest;
    int lowestDifference;
    int largestDifference;
    int score;

    public Review(String hand, int guessedSmallest, int guessedLargest, int lowestDifference, int largestDifference, int score) {
        this.hand = hand;
        this.guessedSmallest = guessedSmallest;
        this.guessedLargest = guessedLargest;
        this.lowestDifference = lowestDifference;
        this.largestDifference = largestDifference;
        this.score = score;
    }
}

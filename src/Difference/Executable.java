package Difference;

import java.util.Scanner;

public class Executable {

    private static final int NUMCARDS = 5;
    private Card[] player = new Card[NUMCARDS];
    private int score = 0;
    private StringBuilder handDealt = new StringBuilder();
    public Executable() {
        Deck deck = new Deck();

        for (int i = 0; i < NUMCARDS; i++) {
            this.player[i] = deck.deal();
            handDealt.append(this.player[i]);
        }
    }

    public int getSmallestDifference(Card[] player) {
        int smallestDifference = 100;

        for (int i = 0; i < player.length; i++) {
            for (int j = i + 1; j < player.length; j++) {
                int diff = Math.abs(player[i].getRankValue() - player[j].getRankValue());
                if (diff < smallestDifference) {
                    smallestDifference = diff;
                }
            }
        }
        return smallestDifference;
    }
    private void setScore(int score) {
        this.score = score;
    }
    private int getScore() {
        return this.score;
    }

    private static void pressKeyToProgress() {
        try {
            System.out.println("Press any key to continue...");
            System.in.read(); // waits for any key press (works in most terminals)
            // clear the rest of the line
            while (System.in.available() > 0) {
                System.in.read();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static <T extends Comparable<T>> void sort(T[] arr) {
        T nextToInsert;
        int index;

        for (int i = 1; i < arr.length; i++) {
            nextToInsert = arr[i];

            index = i - 1;
            while (index >= 0 && arr[index].compareTo(nextToInsert) > 0) {
                arr[index + 1] = arr[index];
                index--;
            }
            arr[index + 1] = nextToInsert;
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Used to record each step of the game
        Review[] results = new Review[3];

        Executable round1 = new Executable();
        Executable round2 = new Executable();
        Executable round3 = new Executable();

        // Variables created
        int largestDifference;
        int lowestDifference;
        int score;
        int totalScore;
        int guessedSmallest;
        int guessedLargest;

        // Round 1
        //-------------------------------------------------------------------------------------------
        System.out.println("Hand 1:");
        System.out.println(round1.handDealt);

        System.out.println("Guess the SMALLEST difference: ");
        guessedSmallest = scanner.nextInt();

        System.out.println("Guess the LARGEST difference: ");
        guessedLargest = scanner.nextInt();

        sort(round1.player);
        largestDifference = round1.player[NUMCARDS-1].getRankValue() - round1.player[0].getRankValue();
        lowestDifference = round1.getSmallestDifference(round1.player);
        score = largestDifference - lowestDifference;

        // Bonus point if both guesses are correct
        if (guessedLargest == largestDifference && guessedSmallest == lowestDifference) {
            System.out.println("Correct guesses for both! +1 bonus point");
            score += 1;
        } else {
            System.out.println("Incorrect Guesses - no bonus point :(");
        }
        round1.setScore(score);

        System.out.println("Smallest difference is " + lowestDifference);
        System.out.println("Largest Difference is " + largestDifference);
        System.out.println("Score is " + round1.getScore());
        System.out.println("\n");

        results[0] = new Review(round1.handDealt.toString(), guessedSmallest,
                guessedLargest, lowestDifference, largestDifference, score);
        //-------------------------------------------------------------------------------------------

        //Round 2
        //-------------------------------------------------------------------------------------------
        System.out.println("Hand 2:");
        System.out.println(round2.handDealt);
        System.out.println("Guess the SMALLEST difference: ");
        guessedSmallest = scanner.nextInt();
        System.out.println("Guess the LARGEST difference: ");
        guessedLargest = scanner.nextInt();
        sort(round2.player);

        largestDifference = round2.player[NUMCARDS-1].getRankValue() - round2.player[0].getRankValue();
        lowestDifference = round2.getSmallestDifference(round2.player);
        score = largestDifference - lowestDifference;

        // Bonus point if both guesses are correct
        if (guessedLargest == largestDifference && guessedSmallest == lowestDifference) {
            System.out.println("Correct guesses for both! +1 bonus point");
            score += 1;
        } else {
            System.out.println("Incorrect Guesses - no bonus point :(");
        }

        round2.setScore(score);

        System.out.println("Smallest difference is " + lowestDifference);
        System.out.println("Largest Difference is " + largestDifference);
        System.out.println("Score is " + round2.getScore());
        System.out.println("\n");

        results[1] = new Review(round2.handDealt.toString(), guessedSmallest,
                guessedLargest, lowestDifference, largestDifference, score);
        //-------------------------------------------------------------------------------------------


        //Round 3
        //-------------------------------------------------------------------------------------------
        System.out.println("Hand 3:");
        System.out.println(round3.handDealt);
        System.out.println("Guess the SMALLEST difference: ");
        guessedSmallest = scanner.nextInt();
        System.out.println("Guess the LARGEST difference: ");
        guessedLargest = scanner.nextInt();
        sort(round3.player);

        largestDifference = round3.player[NUMCARDS-1].getRankValue() - round3.player[0].getRankValue();
        lowestDifference = round3.getSmallestDifference(round3.player);
        score = largestDifference - lowestDifference;

        // Bonus point if both guesses are correct
        if (guessedLargest == largestDifference && guessedSmallest == lowestDifference) {
            System.out.println("Correct guesses for both! +1 bonus point");
            score += 1;
        } else {
            System.out.println("Incorrect Guesses - no bonus point :(");
        }
        round3.setScore(score);

        System.out.println("Smallest difference is " + lowestDifference);
        System.out.println("Largest Difference is " + largestDifference);
        System.out.println("Score is " + round3.getScore());
        System.out.println("\n");

        results[2] = new Review(round3.handDealt.toString(), guessedSmallest,
                guessedLargest, lowestDifference, largestDifference, score);
        //-------------------------------------------------------------------------------------------

        //End of game logic
        //-------------------------------------------------------------------------------------------
        totalScore = round1.getScore() + round2.getScore() + round3.getScore();

        System.out.println("Total score is "  + totalScore);

        // Leaderboard logic

        if (Leaderboard.isHighScore(totalScore)) {
            System.out.print("You made the leaderboard! Enter your name: ");
            scanner.nextLine(); // clear leftover newline
            String playerName = scanner.nextLine();

            Leaderboard.updateLeaderboard(playerName, totalScore);
            System.out.println("Leaderboard updated!");
        } else {
            System.out.println("You didn't make the leaderboard. Better luck next time!");
        }


        System.out.println("\nHere is a replay of the game. Press the enter key to move to next hand");
        System.out.println("\n--- GAME SUMMARY ---");

        for (int i = 0; i < results.length; i++) {
            System.out.println("Round " + (i + 1) + ":");
            System.out.println("Hand: " + results[i].hand);
            System.out.println("Player guessed smallest difference: " + results[i].guessedSmallest);
            System.out.println("Player guessed largest difference: " + results[i].guessedLargest);
            System.out.println("Actual smallest difference: " + results[i].lowestDifference);
            System.out.println("Actual largest difference: " + results[i].largestDifference);
            System.out.println("Score: " + results[i].score);
            System.out.println();
            pressKeyToProgress();
        }
        //-------------------------------------------------------------------------------------------

    }
}

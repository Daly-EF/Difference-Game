package Testing;

import Difference.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

public class LeaderboardTest {

    private static  final String leaderboardTest = "src/TextFiles/leaderboardTest1.txt";
    private File testFile;

    @BeforeEach
    public void setup() {
        testFile = new File(leaderboardTest);
        Leaderboard.setFilePath(leaderboardTest);
    }

    @AfterEach
    public void cleanup() {
        if (testFile.exists()) {
            testFile.delete();
        }
    }

    @Test
    public void testIfFileIsExists() {
        System.out.println("isHighScore() using file: " + testFile);
        assertTrue(Leaderboard.isHighScore(10), "Should return true if file doesn't exist");
    }

    @Test
    public void testIsHighScore_WhenScoreIsHighEnough_ReturnsTrue() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile))) {
            writer.write("Player Name : Score\n");
            writer.write("Alice : 3\nBob : 4\nCharlie : 5\n");
        }

        assertTrue(Leaderboard.isHighScore(6), "Score higher than existing should return true");
    }

    @Test
    public void testIsHighScore_WhenScoreIsTooLow_ReturnsFalse() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile))) {
            writer.write("Player Name : Score\n");
            writer.write("Alice : 8\nBob : 9\nCharlie : 10\n");
        }

        assertFalse(Leaderboard.isHighScore(5), "Should return false if score is lower than all entries");
    }

    @Test
    public void testUpdateLeaderboard_AddsAndSortsCorrectly() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile))) {
            writer.write("Player Name : Score\n");
            writer.write("Alice : 7\nBob : 8\nCharlie : 9\n");
        }

        Leaderboard.updateLeaderboard("Zoe", 10);

        try (BufferedReader reader = new BufferedReader(new FileReader(testFile))) {
            reader.readLine(); // skip header
            String topEntry = reader.readLine();
            assertTrue(topEntry.startsWith("Zoe"), "Zoe should be the new top scorer");
        }
    }

    @Test
    public void testUpdateLeaderboard_ReplacesLowestScore() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(testFile))) {
            writer.write("Player Name : Score\n");
            writer.write("Alice : 4\nBob : 5\nCharlie : 6\n");
        }

        Leaderboard.updateLeaderboard("Dave", 7);

        try (BufferedReader reader = new BufferedReader(new FileReader(testFile))) {
            reader.readLine(); // skip header
            String[] lines = new String[3];
            for (int i = 0; i < 3; i++) {
                lines[i] = reader.readLine();
            }

            assertTrue(lines[0].contains("Dave"), "Dave should be included");
            assertFalse(lines[2].contains("Alice"), "Alice (lowest score) should be replaced");
        }
    }
}
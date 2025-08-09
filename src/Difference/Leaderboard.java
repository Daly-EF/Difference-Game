package Difference;

import java.io.*;

public class Leaderboard {
    private static String FILE_PATH = "src/TextFiles/leaderboard.txt";
    private static final int MAX_PLAYERS = 3;

    public static void setFilePath(String path) {
        FILE_PATH = path;
    }

    public static boolean isHighScore(int newScore) {
        Player[] entries = new Player[MAX_PLAYERS];
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equalsIgnoreCase("Player Name : Score")) continue;

                String[] parts = line.split(" : ");
                if (parts.length == 2 && count < MAX_PLAYERS) {
                    String name = parts[0].trim();
                    int score = Integer.parseInt(parts[1].trim());
                    entries[count++] = new Player(name, score);
                }
            }
        } catch (IOException e) {
            // If file doesn't exist, allow any score in
            return true;
        }

        // If there's room, player makes it
        if (count < MAX_PLAYERS) return true;

        // Find the lowest score
        int lowest = entries[0].score;
        for (int i = 1; i < count; i++) {
            if (entries[i].score < lowest) {
                lowest = entries[i].score;
            }
        }

        return newScore > lowest;
    }


    public static void updateLeaderboard(String playerName, int newScore) {
        Player[] entries = new Player[MAX_PLAYERS];
        int count = 0;

        // Read existing leaderboard
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().equalsIgnoreCase("Player Name : Score")) continue;

                String[] parts = line.split(" : ");
                if (parts.length == 2 && count < MAX_PLAYERS) {
                    String name = parts[0].trim();
                    int score = Integer.parseInt(parts[1].trim());
                    entries[count++] = new Player(name, score);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read leaderboard file. Creating a new one.");
        }

        // Insert player if they beat someone
        // Create a new array one Player bigger
        Player[] extended = new Player[count + 1];
        for (int i = 0; i < count; i++) {
            extended[i] = entries[i];
        }
        extended[count] = new Player(playerName, newScore);
        count++;

        // Sort array by score (descending) using insertion sort
        for (int i = 1; i < count; i++) {
            Player temp = extended[i];
            int j = i - 1;
            while (j >= 0 && extended[j].score < temp.score) {
                extended[j + 1] = extended[j];
                j--;
            }
            extended[j + 1] = temp;
        }

        // Step 4: Copy top 3 back to entries[]
        for (int i = 0; i < MAX_PLAYERS && i < count; i++) {
            entries[i] = extended[i];
        }

        // Write updated leaderboard
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            writer.write("Player Name : Score\n");
            for (int i = 0; i < MAX_PLAYERS && entries[i] != null; i++) {
                writer.write(entries[i].toString() + "\n");
            }
        } catch (IOException e) {
            System.out.println("Could not write leaderboard file.");
        }
    }
}


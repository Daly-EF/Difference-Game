# Difference Card Game 🎴

A console-based Java card game where players guess the smallest and largest differences between card ranks in a dealt hand.  
The game runs for three rounds and includes a persistent leaderboard to track top scores.

---

## 📌 Features
- Deal a random hand of **5 cards** each round
- Guess the **smallest** and **largest** rank differences
- Earn points based on the accuracy of guesses (+ bonus for both correct)
- Automatic **sorting** of hands
- **Leaderboard** saved to file (`leaderboard.txt`)
- Robust **unit testing** with JUnit
- Follows **assignment requirement** of *no Java Collections* — arrays and custom structures only

---

## 🗂️ Project Structure

Difference/
│── Card.java # Card object with rank and suit
│── Deck.java # Deck of 52 cards with shuffle and deal logic
│── Executable.java # Main game logic (3 rounds, scoring)
│── Leaderboard.java # File I/O for storing and retrieving high scores
│── Player.java # Data structure for leaderboard entries
│── Review.java # Stores game round summary

Testing/
│── CardTest.java # Unit tests for Card class
│── DeckTest.java # Unit tests for Deck class
│── ExecutableTest.java # Unit tests for game logic and scoring
│── LeaderboardTest.java # Unit tests for leaderboard I/O logic

src/TextFiles/
│── leaderboard.txt # Persistent leaderboard data file


---

## 🚀 How to Run
### Prerequisites
- Java 8 or above
- JUnit 4 or 5 (for running tests)

### Run the Game
```bash
# Compile
javac Difference/*.java

# Run
java Difference.Executable

🧪 Running Tests

The project includes JUnit tests for all major components.

# Example using Maven (if configured)
mvn test

# Or run from IDE (IntelliJ / Eclipse) by right-clicking test classes

🧠 Game Rules

    A deck is shuffled each round.

    You are dealt 5 cards.

    Guess the smallest and largest differences between any two card ranks in the hand.

    Score = largest difference - smallest difference

    +1 bonus point if both guesses are correct.

    After 3 rounds, the total score is checked against the leaderboard.

🛠️ Algorithms & Data Structures

    Insertion Sort → Used for ordering cards in the hand (small dataset)

    Fisher-Yates Shuffle → Used for randomizing the deck

    Arrays Only → No Java Collections, all data stored in fixed-size arrays

    StringBuilder → Efficiently build hand display output

📈 Testing

Unit tests cover:

    Card creation and comparison

    Deck size, shuffle, and deal logic

    Smallest and largest difference calculation

    Sorting method

    Leaderboard file I/O and sorting

Edge cases tested:

    Duplicate ranks

    Equal smallest/largest difference

    Missing leaderboard file

    Deck exhaustion

🔒 Security Considerations

    Safe file handling using try-with-resources

    Input validation for numeric guesses

    Separate leaderboard file path for tests to prevent overwriting real data

📄 License

This project was developed for academic purposes and is not licensed for commercial use.


---

Do you want me to also **add a short “How the game looks” demo section** in the README with sample console output so your GitHub page is more engaging? That would make it stand out visually.


package assignment2;

import java.util.List;

/**
 * Shared lifecycle and interaction contract for console games.
 */
public interface Game {
    String getGameName();
    boolean isValidGuess(String input);
    void processGuess(String guess);
    List<GuessRecord> getHistory();
    int getRemainingGuesses();
    boolean isWon();
    boolean isOver();
    String getSecretForLoss();
}

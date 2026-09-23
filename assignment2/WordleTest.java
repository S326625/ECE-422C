package assignment2;

import java.util.Arrays;

public class WordleTest {
    public static void main(String[] args) {
        WordleGame game = new WordleGame(
                Arrays.asList("APPLE", "ALLEY", "AMPLE", "BANAL", "PAPER", "FUZZY", "ALARM"),
                false, "APPLE");

        check("CPAPA", game.evaluateGuess("ALLEY"));
        check("CPAPA", new WordleGame(
                Arrays.asList("APPLE", "ALLEY"), false, "APPLE").evaluateGuess("ALLEY"));
        check("PPCPA", new WordleGame(
                Arrays.asList("APPLE", "PAPER"), false, "APPLE").evaluateGuess("PAPER"));
        check("CPAAA", new WordleGame(
                Arrays.asList("APPLE", "ALARM"), false, "APPLE").evaluateGuess("ALARM"));

        check(false, game.isValidGuess("XXXXX"));
        check(6, game.getRemainingGuesses());
        game.processGuess("ALLEY");
        check(5, game.getRemainingGuesses());
        check("CPAPA", game.getHistory().get(0).getFeedback());
        System.out.println("Wordle tests passed.");
    }

    private static void check(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("Expected " + expected + " but got " + actual);
        }
    }
}

package assignment2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MastermindGame implements Game {
    private final GameConfiguration config;
    private final String secretCode;
    private final List<GuessRecord> history;
    private int remainingGuesses;
    private boolean isWon = false;
    private boolean isOver = false;

    public MastermindGame(GameConfiguration config, boolean testMode) {
        this.config = config;
        this.history = new ArrayList<>();
        this.remainingGuesses = config.getMaxGuesses();
        this.secretCode = generateSecretCode();

        if(testMode) {
            System.out.println("DEBUG: Secret code is " + secretCode);
        }
    }

    private String generateSecretCode() {
        Random random = new Random();
        char[] colors = config.getLegalColors();
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < config.getPegLength(); i++) {
            sb.append(colors[random.nextInt(colors.length)]);
        }
        return sb.toString();
    }

    public boolean isValidGuess(String input) {
        if (input == null || input.length() != config.getPegLength()) {
            return false;
        }
        for (int i = 0; i < input.length(); i++) {
            if (!config.isValidColor(input.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public String evaluateGuess(String guess) {
        int blackPegs = 0;
        int whitePegs = 0;
        char[] secretChars = secretCode.toCharArray();
        char[] guessChars = guess.toCharArray();
        boolean[] secretMatched = new boolean[secretChars.length];
        boolean[] guessMatched = new boolean[guessChars.length];

        for (int i = 0; i < secretChars.length; i++) {
            if (guessChars[i] == secretChars[i]) {
                blackPegs++;
                secretMatched[i] = true;
                guessMatched[i] = true;
            }
        }

        for (int i = 0; i < guessChars.length; i++) {
            if (guessMatched[i]) continue;
            for (int j = 0; j < secretChars.length; j++) {
                if (!secretMatched[j] && guessChars[i] == secretChars[j]) {
                    whitePegs++;
                    secretMatched[j] = true;
                    break;
                }
            }
        }

        return blackPegs + "B_" + whitePegs + "W";
    }

    public void processGuess(String guess) {
        String feedback = evaluateGuess(guess);
        history.add(new GuessRecord(guess, feedback));
        remainingGuesses--;

        if (feedback.startsWith(config.getPegLength() + "B")) {
            isWon = true;
            isOver = true;
        } else if (remainingGuesses <= 0) {
            isOver = true;
        }
    }

    public List<GuessRecord> getHistory() { return history; }
    public int getRemainingGuesses() { return remainingGuesses; }
    public boolean isWon() { return isWon; }
    public boolean isOver() { return isOver; }
    public String getSecretCode() { return secretCode; }
    public String getGameName() { return "Mastermind"; }
    public String getSecretForLoss() { return secretCode; }
}

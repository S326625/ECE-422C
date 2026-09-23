package assignment2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class WordleGame implements Game {
    public static final int DEFAULT_WORD_LENGTH = 5;
    public static final int DEFAULT_MAX_GUESSES = 6;

    private final Set<String> allowedWords;
    private final String secretWord;
    private final int wordLength;
    private final List<GuessRecord> history = new ArrayList<>();
    private int remainingGuesses;
    private boolean won;
    private boolean over;

    public WordleGame(Collection<String> words, boolean testMode, String testSecret) {
        if (words == null || words.isEmpty()) {
            throw new IllegalArgumentException("The Wordle word list cannot be empty.");
        }
        this.allowedWords = normalizeWords(words);
        this.wordLength = determineWordLength(allowedWords);
        this.remainingGuesses = DEFAULT_MAX_GUESSES;

        String normalizedSecret = testSecret == null ? null : testSecret.trim().toUpperCase();
        if (normalizedSecret != null) {
            if (!isWord(normalizedSecret) || !allowedWords.contains(normalizedSecret)) {
                throw new IllegalArgumentException("The test secret must be in the word list.");
            }
            this.secretWord = normalizedSecret;
        } else {
            List<String> candidates = new ArrayList<>(allowedWords);
            this.secretWord = candidates.get(new Random().nextInt(candidates.size()));
        }

        if (testMode) {
            System.out.println("DEBUG: Secret word is " + secretWord);
        }
    }

    public WordleGame(Collection<String> words, boolean testMode) {
        this(words, testMode, null);
    }

    public static Set<String> loadDefaultWords() {
        Set<String> words = new HashSet<>();
        Path externalFile = Paths.get("wordlist.txt");
        if (!Files.exists(externalFile)) {
            externalFile = Paths.get("assignment2", "wordlist.txt");
        }
        if (Files.exists(externalFile)) {
            try {
                words.addAll(Files.readAllLines(externalFile, StandardCharsets.UTF_8));
            } catch (IOException e) {
                throw new IllegalStateException("Unable to read wordlist.txt.", e);
            }
        } else {
            try (InputStream stream = WordleGame.class.getResourceAsStream("wordlist.txt")) {
                if (stream == null) {
                    throw new IllegalStateException("Word list not found: wordlist.txt");
                }
                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        words.add(line);
                    }
                }
            } catch (IOException e) {
                throw new IllegalStateException("Unable to read the bundled word list.", e);
            }
        }
        return normalizeWords(words);
    }

    private static Set<String> normalizeWords(Collection<String> words) {
        Set<String> normalized = new HashSet<>();
        for (String word : words) {
            if (word != null && !word.trim().isEmpty()) {
                normalized.add(word.trim().toUpperCase());
            }
        }
        return normalized;
    }

    private static int determineWordLength(Set<String> words) {
        int length = words.iterator().next().length();
        if (length != DEFAULT_WORD_LENGTH) {
            throw new IllegalArgumentException("Wordle requires five-letter words.");
        }
        for (String word : words) {
            if (word.length() != length || !word.matches("[A-Z]+")) {
                throw new IllegalArgumentException("Word list contains an invalid word: " + word);
            }
        }
        return length;
    }

    private boolean isWord(String word) {
        return word.length() == wordLength && word.matches("[A-Z]+");
    }

    @Override
    public boolean isValidGuess(String input) {
        if (input == null) {
            return false;
        }
        String guess = input.trim().toUpperCase();
        return isWord(guess) && allowedWords.contains(guess);
    }

    @Override
    public void processGuess(String guess) {
        String normalizedGuess = guess.trim().toUpperCase();
        if (!isValidGuess(normalizedGuess) || isOver()) {
            throw new IllegalArgumentException("Cannot process an invalid or completed guess.");
        }
        String feedback = evaluateGuess(normalizedGuess);
        history.add(new GuessRecord(normalizedGuess, feedback));
        remainingGuesses--;
        won = normalizedGuess.equals(secretWord);
        over = won || remainingGuesses == 0;
    }

    public String evaluateGuess(String guess) {
        String normalizedGuess = guess.trim().toUpperCase();
        char[] result = new char[wordLength];
        char[] secret = secretWord.toCharArray();
        char[] candidate = normalizedGuess.toCharArray();
        boolean[] usedSecret = new boolean[wordLength];

        for (int i = 0; i < wordLength; i++) {
            if (candidate[i] == secret[i]) {
                result[i] = 'C';
                usedSecret[i] = true;
            }
        }
        for (int i = 0; i < wordLength; i++) {
            if (result[i] != 0) {
                continue;
            }
            result[i] = 'A';
            for (int j = 0; j < wordLength; j++) {
                if (!usedSecret[j] && candidate[i] == secret[j]) {
                    result[i] = 'P';
                    usedSecret[j] = true;
                    break;
                }
            }
        }
        return new String(result);
    }

    public List<GuessRecord> getHistory() { return history; }
    public int getRemainingGuesses() { return remainingGuesses; }
    public boolean isWon() { return won; }
    public boolean isOver() { return over; }
    public String getSecretWord() { return secretWord; }
    public String getGameName() { return "Wordle"; }
    public String getSecretForLoss() { return secretWord; }
}

package assignment2;

import java.util.Scanner;

public class GameController {
    private final MastermindGame game;
    private final Scanner scanner;

    public GameController(MastermindGame game, Scanner scanner) {
        this.game = game;
        this.scanner = scanner;
    }

    public void run() {
        System.out.println("Welcome to Mastermind!");
        System.out.println("You have " + game.getRemainingGuesses() + " guesses to find the secret code.");

        while (!game.isOver()) {
            System.out.print("Enter guess (or HISTORY): ");
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("HISTORY")) {
                printHistory();
                continue;
            }

            if (!game.isValidGuess(input)) {
                System.out.println("Invalid guess. Try again.");
                continue;
            }

            game.processGuess(input);
            GuessRecord latest = game.getHistory().get(game.getHistory().size() - 1);
            System.out.println(latest.getGuess() + " -> " + latest.getFeedback());
            System.out.println("Guesses remaining: " + game.getRemainingGuesses());
        }

        if (game.isWon()) {
            System.out.println("You win!");
        } else {
            System.out.println("You lose! The secret code was: " + game.getSecretCode());
        }
    }

    private void printHistory() {
        if (game.getHistory().isEmpty()) {
            System.out.println("No guesses made yet.");
            return;
        }
        System.out.println("--- Guess History ---");
        for (int i = 0; i < game.getHistory().size(); i++) {
            GuessRecord record = game.getHistory().get(i);
            System.out.println((i + 1) + ": " + record.getGuess() + " -> " + record.getFeedback());
        }
        System.out.println("---------------------");
    }
}
package assignment2;

public class MastermindRegressionTest {
    public static void main(String[] args) {
        GameConfiguration config = new GameConfiguration();
        config.setMaxGuesses(1);
        MastermindGame game = new MastermindGame(config, false);
        if (!game.isValidGuess("BGRP") || game.isValidGuess("ZZZZ")) {
            throw new AssertionError("Mastermind validation regression.");
        }
        game.processGuess(game.getSecretCode());
        if (!game.isWon() || !game.isOver()) {
            throw new AssertionError("Mastermind win regression.");
        }
        System.out.println("Mastermind regression tests passed.");
    }
}

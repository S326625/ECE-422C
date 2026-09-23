package assignment2;

import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        if (args.length < 1
                || (!args[0].equalsIgnoreCase("mastermind")
                && !args[0].equalsIgnoreCase("wordle"))) {
            System.out.println("Usage: java assignment2.Driver mastermind|wordle [test] [secret]");
            return;
        }

        boolean testMode = args.length > 1 && args[1].equalsIgnoreCase("test");
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            Game game;
            if (args[0].equalsIgnoreCase("mastermind")) {
                game = new MastermindGame(new GameConfiguration(), testMode);
            } else {
                String testSecret = args.length > 2 ? args[2] : null;
                game = new WordleGame(WordleGame.loadDefaultWords(), testMode, testSecret);
            }
            GameController controller = new GameController(game, scanner);
            controller.run();

            System.out.println("Play another game? (Y/N): ");
            String response = scanner.nextLine().trim();
            playAgain = response.equalsIgnoreCase("Y") || response.equalsIgnoreCase("YES");
            testMode = false;
        }
        scanner.close();
    }
}
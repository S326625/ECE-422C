package assignment2;

import java.util.Scanner;

public class Driver {
    public static void main(String[] args) {
        if(args.length < 1 || !args[0].equalsIgnoreCase("mastermind")) {
            System.out.println("Usage: java assignment2.Driver mastermind[test]");
            return;
        }

        boolean testMode = args.length > 1 && args[1].equalsIgnoreCase("test");
        Scanner scanner = new Scanner(System.in);
        boolean playAgain = true;

        GameConfiguration config = new GameConfiguration();

        while (playAgain) {
            MastermindGame game = new MastermindGame(config, testMode);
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
import java.util.Scanner;
import java.util.Random;

public class RockPaperScissor {
    private static final String[] CHOICES = {"Rock", "Paper", "Scissor"};
    private static int playerWins = 0;
    private static int computerWins = 0;
    private static int draws = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String playAgain = "yes";

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   Welcome to Rock Paper Scissor Game   ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        while (playAgain.equalsIgnoreCase("yes") || playAgain.equalsIgnoreCase("y")) {
            playRound(scanner);

            System.out.println("\nDo you want to play again? (yes/no): ");
            playAgain = scanner.nextLine().trim();
        }

        displayFinalStats();
        scanner.close();
    }

    private static void playRound(Scanner scanner) {
        System.out.println("\n--- New Round ---");
        System.out.println("Enter your choice (Rock/Paper/Scissor): ");
        String playerChoice = scanner.nextLine().trim();

        if (!isValidChoice(playerChoice)) {
            System.out.println("Invalid choice! Please enter Rock, Paper, or Scissor.");
            playRound(scanner);
            return;
        }

        String computerChoice = getComputerChoice();

        System.out.println("\nYou chose: " + playerChoice);
        System.out.println("Computer chose: " + computerChoice);

        determineWinner(playerChoice, computerChoice);

        displayScore();
    }

    private static boolean isValidChoice(String choice) {
        for (String c : CHOICES) {
            if (c.equalsIgnoreCase(choice)) {
                return true;
            }
        }
        return false;
    }

    private static String getComputerChoice() {
        Random random = new Random();
        int randomIndex = random.nextInt(CHOICES.length);
        return CHOICES[randomIndex];
    }

    private static void determineWinner(String player, String computer) {
        player = player.toLowerCase();
        computer = computer.toLowerCase();

        if (player.equals(computer)) {
            System.out.println("\n🤝 It's a Draw!");
            draws++;
        } else if (isPlayerWinner(player, computer)) {
            System.out.println("\n🎉 You Win!");
            playerWins++;
        } else {
            System.out.println("\n💻 Computer Wins!");
            computerWins++;
        }
    }

    private static boolean isPlayerWinner(String player, String computer) {
        return (player.equals("rock") && computer.equals("scissor")) ||
               (player.equals("paper") && computer.equals("rock")) ||
               (player.equals("scissor") && computer.equals("paper"));
    }

    private static void displayScore() {
        System.out.println("\n┌─ Current Score ─┐");
        System.out.println("│ You: " + playerWins);
        System.out.println("│ Computer: " + computerWins);
        System.out.println("│ Draws: " + draws);
        System.out.println("└─────────────────┘");
    }

    private static void displayFinalStats() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║         Final Game Statistics          ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ Your Wins: " + String.format("%-29s", playerWins) + "║");
        System.out.println("║ Computer Wins: " + String.format("%-26s", computerWins) + "║");
        System.out.println("║ Draws: " + String.format("%-32s", draws) + "║");

        int totalGames = playerWins + computerWins + draws;
        System.out.println("║ Total Games: " + String.format("%-28s", totalGames) + "║");

        if (totalGames > 0) {
            double winPercentage = (double) playerWins / totalGames * 100;
            System.out.println("║ Win Rate: " + String.format("%.2f%%", winPercentage) + String.format("%-27s", "") + "║");
        }

        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("\nThanks for playing! Goodbye! 👋");
    }
}

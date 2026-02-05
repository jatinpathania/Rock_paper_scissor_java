import java.util.Scanner;

public class RockPaperScissor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter total rounds to play: ");
        int rounds = sc.nextInt();
        
        int playerScore = 0;
        int compScore = 0;
        
        System.out.println("Enter 1 for Rock, 2 for Paper, 3 for Scissor\n");
        
        for(int i = 0; i< rounds; i++) {
            System.out.print("Round " + (i+1) + " - Your choice (1/2/3): ");
            int playerMove = sc.nextInt();
            
            int compMove = (int)(Math.random() * 3) + 1;
            
            String[] moves = {"", "Rock", "Paper", "Scissor"};
            System.out.println("You chose: " + moves[playerMove]);
            System.out.println("Computer chose: " + moves[compMove]);
            
            if(playerMove == compMove) {
                System.out.println("Draw!\n");
            } else if((playerMove == 1 && compMove == 3) || 
                      (playerMove == 2 && compMove == 1) || 
                      (playerMove == 3 && compMove == 2)) {
                System.out.println("You Won!\n");
                playerScore++;
            } else {
                System.out.println("Computer Won!\n");
                compScore++;
            }
        }
        
        System.out.println("=== Final Results ===");
        System.out.println("Your Score: " + playerScore);
        System.out.println("Computer Score: " + compScore);
        
        if(playerScore > compScore) {
            System.out.println("YOU ARE THE WINNER!");
        } else if(compScore > playerScore) {
            System.out.println("COMPUTER IS THE WINNER!");
        } else {
            System.out.println("MATCH IS TIE!");
        }
        
        sc.close();
    }
}

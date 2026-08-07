import java.util.Random;
import java.util.Scanner;

public class Game {

    static String playRound(String player, String computer) {
        if (player.equals(computer))
            return "Draw";

        if ((player.equals("Rock") && computer.equals("Scissors")) ||
            (player.equals("Paper") && computer.equals("Rock")) ||
            (player.equals("Scissors") && computer.equals("Paper")))
            return "Player Wins";

        return "Computer Wins";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        String[] moves = {"Rock", "Paper", "Scissors"};

        int wins = 0, losses = 0, draws = 0;

        for (int i = 1; i <= 5; i++) {

            System.out.print("Round " + i + " Enter Rock/Paper/Scissors: ");
            String player = sc.next();

            String computer = moves[random.nextInt(3)];

            String result = playRound(player, computer);

            System.out.println("Computer: " + computer);
            System.out.println(result);

            if (result.equals("Player Wins"))
                wins++;
            else if (result.equals("Computer Wins"))
                losses++;
            else
                draws++;
        }

        System.out.println("\nWins = " + wins);
        System.out.println("Losses = " + losses);
        System.out.println("Draws = " + draws);
        System.out.printf("Win Percentage = %.2f%%", (wins * 100.0) / 5);

        sc.close();
    }
}
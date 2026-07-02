import java.util.Scanner;

public class CoinGame{
    Coin coin;
    boolean isWinner;
    int totalRounds, totalHeads, totalTails;

    public CoinGame() {
        coin = new Coin();
        isWinner = false;
        totalRounds = 3;
        totalHeads = 0;
        totalTails = 0;
    }

    public String play() {
        coin.toss();

        if (coin.getFacevalue() == 1) {
            isWinner = true;
            return "Heads";
        } else {
            isWinner = false;
            return "Tails";
        }
    }

    public boolean hasWon() {
        return isWinner;
    }

    public static void main(String[] args) {
        CoinGame game = new CoinGame();
        String outcome;

        System.out.println("Who are you?");
        Scanner scanner = new Scanner(System.in);
        String playerName = scanner.nextLine();
        System.out.println("Hello, " + playerName + "!");

        System.out.println("Tossing a coin...");

        for (int round = 1; round <= game.totalRounds; round++) {
            outcome = game.play();
            System.out.println("Round " + round + ": " + outcome);

            if (game.hasWon()) {
                game.totalHeads++;
            } else {
                game.totalTails++;
            }
        }

        System.out.println("Heads: " + game.totalHeads + ", Tails: " + game.totalTails);
        
        if (game.totalHeads > game.totalTails) {
            System.out.println(playerName + " won");
        } else {
            System.out.println(playerName + " lost");
        }
    }
}
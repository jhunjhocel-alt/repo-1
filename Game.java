import java.util.Scanner;

public class Game {
    private Scanner input = new Scanner(System.in);
    private Player player = new Player();
    private Deck deck = new Deck();

    public void startGame() {
        System.out.println("================================");
        System.out.println("        TRIPLE JACKPOT");
        System.out.println("================================");
        System.out.println("Starting Balance: 1000 Points");

        boolean running = true;

        while (running && player.getBalance() >= 1) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("Balance: " + player.getBalance());
            System.out.println("High Score: " + player.getHighScore());
            System.out.println("[1] PLAY");
            System.out.println("[2] STATISTICS");
            System.out.println("[3] HOW TO PLAY");
            System.out.println("[4] EXIT");
            System.out.print("Choose: ");

            int choice = readNumber();

            switch (choice) {
                case 1:
                    playRound();
                    break;
                case 2:
                    showStatistics();
                    break;
                case 3:
                    showRules();
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        System.out.println("\n========== GAME OVER ==========");
        System.out.println("Final Balance: " + player.getBalance());
        showStatistics();
        input.close();
    }

    private void playRound() {
        System.out.println("\n========== SPIN GAME ==========");
        System.out.println("Balance: " + player.getBalance());
        System.out.print("Enter bet: ");

        int bet = readNumber();

        if (bet <= 0 || bet > player.getBalance()) {
            System.out.println("Invalid bet!");
            return;
        }

        player.placeBet(bet);

        Card a = deck.drawCard();
        Card b = deck.drawCard();
        Card c = deck.drawCard();

        System.out.println("\nSpinning...");
        pause();

        System.out.println("+----------------------+");
        System.out.println("| " + a.getSymbol());
        pause();
        System.out.println("| " + b.getSymbol());
        pause();
        System.out.println("| " + c.getSymbol());
        System.out.println("+----------------------+");

        int reward = calculateReward(a, b, c, bet);

        if (reward > 0) {
            player.recordWin(reward);

            int bonus = Math.min(player.getStreak() * 5, 50);
            reward += bonus;
            player.addPoints(reward);

            System.out.println("\n*** YOU WIN! ***");
            System.out.println("Reward: " + reward + " Points");
            System.out.println("Streak Bonus: " + bonus);
        } else {
            player.recordLoss();
            System.out.println("\nNO MATCH! TRY AGAIN!");
        }

        System.out.println("Balance: " + player.getBalance());
    }

    private int calculateReward(Card a, Card b, Card c, int bet) {
        if (a.getSymbol().equals(b.getSymbol()) &&
            b.getSymbol().equals(c.getSymbol())) {
            return bet * a.getMultiplier();
        }

        if (a.getSymbol().equals(b.getSymbol()) ||
            a.getSymbol().equals(c.getSymbol()) ||
            b.getSymbol().equals(c.getSymbol())) {
            return (bet * 3) / 2;
        }

        return 0;
    }

    private void showStatistics() {
        System.out.println("\n========== STATISTICS ==========");
        System.out.println("Total Spins: " + player.getTotalSpins());
        System.out.println("Wins: " + player.getWins());
        System.out.println("Losses: " + player.getLosses());
        System.out.println("Balance: " + player.getBalance());
        System.out.println("High Score: " + player.getHighScore());
        System.out.println("Best Streak: " + player.getBestStreak());
        System.out.println("Biggest Jackpot: " + player.getBiggestJackpot());
    }

    private void showRules() {
        System.out.println("\n========== GAME RULES ==========");
        System.out.println("Starting Balance: 1000 Points");
        System.out.println("CHERRY x3 = 3x Bet");
        System.out.println("STAR x3 = 5x Bet");
        System.out.println("DIAMOND x3 = 10x Bet");
        System.out.println("SEVEN x3 = 20x Bet");
        System.out.println("CROWN x3 = 50x Bet");
        System.out.println("Any 2 Matching = 1.5x Bet");
        System.out.println("Lucky Streak = Bonus Points");
    }

    private int readNumber() {
        while (!input.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            input.next();
        }
        return input.nextInt();
    }

    private void pause() {
        try {
            Thread.sleep(400);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
public class Player {
    private int balance = 1000;
    private int highScore = 1000;
    private int totalSpins;
    private int wins;
    private int losses;
    private int streak;
    private int bestStreak;
    private int biggestJackpot;

    public int getBalance() { return balance; }
    public int getHighScore() { return highScore; }
    public int getTotalSpins() { return totalSpins; }
    public int getWins() { return wins; }
    public int getLosses() { return losses; }
    public int getStreak() { return streak; }
    public int getBestStreak() { return bestStreak; }
    public int getBiggestJackpot() { return biggestJackpot; }

    public void placeBet(int bet) {
        balance -= bet;
        totalSpins++;
    }

    public void addPoints(int points) {
        balance += points;
        highScore = Math.max(highScore, balance);
    }

    public void recordWin(int reward) {
        wins++;
        streak++;
        bestStreak = Math.max(bestStreak, streak);
        biggestJackpot = Math.max(biggestJackpot, reward);
    }

    public void recordLoss() {
        losses++;
        streak = 0;
    }
}
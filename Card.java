public class Card {
    private String symbol;
    private int multiplier;

    public Card(String symbol, int multiplier) {
        this.symbol = symbol;
        this.multiplier = multiplier;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getMultiplier() {
        return multiplier;
    }
}
import java.util.Random;

public class Deck {
    private Card[] cards;
    private Random random;

    public Deck() {
        cards = new Card[] {
            new Card("CHERRY", 3),
            new Card("STAR", 5),
            new Card("DIAMOND", 10),
            new Card("SEVEN", 20),
            new Card("CROWN", 50)
        };

        random = new Random();
    }

    public Card drawCard() {
        return cards[random.nextInt(cards.length)];
    }
}
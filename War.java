import java.util.Random;

public class War {

    private static final char[] SUITS = {'s', 'h', 'd', 'c'};
    private static final Random RNG = new Random();

    private static char randomSuit() {
        return SUITS[RNG.nextInt(SUITS.length)];
    }

    private static int randomValue() {
        return RNG.nextInt(13) + 1; // 1..13 (Ace = 1 low)
    }

    /**
     * Returns a random suit that is different from the current suit.
     * This helper prevents War from dealing two identical cards.
     */
    private static char differentSuit(char current) {
        char newSuit;

        do {
            newSuit = randomSuit();
        } while (newSuit == current);

        return newSuit;
    }

    public static void main(String[] args) {
        // Create two cards with random suit and value.
        Card player = new Card(randomSuit(), randomValue());
        Card computer = new Card(randomSuit(), randomValue());

        // Ensure the two cards are not exactly the same.
        // If both value and suit match, change the computer card suit.
        if (player.getValue() == computer.getValue() && player.getSuit() == computer.getSuit()) {
            computer.setSuit(differentSuit(computer.getSuit()));
        }

        // Print both cards.
        System.out.println("Player card: " + player);
        System.out.println("Computer card: " + computer);

        // Compare values only. Suits do not break ties.
        if (player.getValue() == computer.getValue()) {
            System.out.println("Result: Tie.");
        } else if (player.getValue() > computer.getValue()) {
            System.out.println("Result: Player wins.");
        } else {
            System.out.println("Result: Computer wins.");
        }
    }
}

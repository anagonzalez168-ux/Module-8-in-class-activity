public class Card {
    // Fields for the card suit and value.
    // Valid suits: 's', 'h', 'd', 'c'
    // Valid values: 1 through 13
    private char suit;
    private int value;

    /**
     * Creates a Card object with the selected suit and value.
     * The value is assigned through setValue so validation is enforced.
     */
    public Card(char suit, int value) {
        this.suit = suit;
        setValue(value);
    }

    public char getSuit() {
        return suit;
    }

    public int getValue() {
        return value;
    }

    public void setSuit(char suit) {
        this.suit = suit;
    }

    /**
     * Sets the card value after validation.
     * If the value is outside 1 through 13, the card is assigned a default value of 1.
     */
    public void setValue(int value) {
        if (value < 1 || value > 13) {
            this.value = 1;
        } else {
            this.value = value;
        }
    }

    @Override
    public String toString() {
        return value + " of " + suitToName(suit);
    }

    private String suitToName(char s) {
        return switch (s) {
            case 's' -> "Spades";
            case 'h' -> "Hearts";
            case 'd' -> "Diamonds";
            case 'c' -> "Clubs";
            default -> "Unknown";
        };
    }
}

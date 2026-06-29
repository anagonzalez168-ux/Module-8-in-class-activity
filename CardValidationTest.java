public class CardValidationTest {
    public static void main(String[] args) {
        Card valueZero = new Card('s', 0);
        Card valueFourteen = new Card('h', 14);
        Card validValue = new Card('d', 11);

        System.out.println("Testing Card validation:");
        System.out.println("Input value 0 becomes: " + valueZero);
        System.out.println("Input value 14 becomes: " + valueFourteen);
        System.out.println("Input value 11 remains: " + validValue);
    }
}

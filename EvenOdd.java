import java.util.Scanner;

public class EvenOdd {

    /**
     * Returns true when n is even, otherwise false.
     * The modulus operator (%) gives the remainder after division by 2.
     */
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter an integer.
        System.out.print("Enter an integer: ");

        // Read the integer from the user.
        int num = sc.nextInt();

        // Call isEven(num) and display whether the number is even or odd.
        if (isEven(num)) {
            System.out.println(num + " is even.");
        } else {
            System.out.println(num + " is odd.");
        }

        sc.close();
    }
}

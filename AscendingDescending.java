import java.util.Scanner;

public class AscendingDescending {

    /**
     * Sorts three integers in ascending order by using simple swap logic.
     * This approach is short and readable because only three numbers are involved.
     */
    public static int[] sort3Ascending(int a, int b, int c) {
        if (a > b) {
            int temp = a;
            a = b;
            b = temp;
        }

        if (a > c) {
            int temp = a;
            a = c;
            c = temp;
        }

        if (b > c) {
            int temp = b;
            b = c;
            c = temp;
        }

        return new int[]{a, b, c};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Prompt user to enter three integers.
        System.out.print("Enter three integers separated by spaces: ");

        // Read three integers.
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        // Call sort3Ascending(a, b, c).
        int[] sorted = sort3Ascending(a, b, c);

        // Display ascending order.
        System.out.println("Ascending: " + sorted[0] + " " + sorted[1] + " " + sorted[2]);

        // Display descending order.
        System.out.println("Descending: " + sorted[2] + " " + sorted[1] + " " + sorted[0]);

        sc.close();
    }
}

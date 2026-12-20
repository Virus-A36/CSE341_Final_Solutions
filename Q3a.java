import java.util.Scanner;

public class Q3a {
    static final double PRICE = 500;

    static void book(int n) {
        if (n < 0) throw new IllegalArgumentException("Invalid number of tickets.");
        if (n == 0) throw new IllegalStateException("No tickets selected.");
        System.out.println("Total cost: " + (n * PRICE));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 2; i++) {   // two booking attempts, as in the sample output
            try {
                System.out.print("Enter number of tickets: ");
                int n = sc.nextInt();
                book(n);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("Booking process completed.");
            }
        }
    }
}

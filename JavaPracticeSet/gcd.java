import java.util.Scanner;

public class gcd {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter the first number: ");
            int n1 = sc.nextInt();
            System.out.print("Enter the second number: ");
            int n2 = sc.nextInt();

            // Handle edge cases where one or both numbers are zero
            if (n1 < 0 || n2 < 0) {
                System.out.println("Please enter non-negative integers.");
                return;
            }

            // Compute GCD using Euclidean algorithm
            int gcd = computeGCD(n1, n2);
            System.out.println("GCD is: " + gcd);
        }
    }

    private static int computeGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}

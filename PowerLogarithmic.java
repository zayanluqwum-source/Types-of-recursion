import java.util.Scanner;

public class PowerLogarithmic {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the base(x):");
        int x = sc.nextInt();
        System.out.print("Enter the exponent (e):");
        int e = sc.nextInt();
        // call the power method to calculate x*e
        int xpe = power(x, e);
        // Print the result
        System.out.println("Result:" + xpe);
    }

    // Method to compute the power using logarithmic time complexity (o(logn))
    public static int power(int x, int e) {
        // Base case:x^0 = 1
        if (e == 0) {
            return 1;
        }
        // Recursive case: Computeer power for e/2
        int xpeb2 = power(x, e / 2);
        // Calculate x^e using the result for x^(e/2)
        int xe = xpeb2 * xpeb2;
        // if e is odd,multiply the result by x
        if (e % 2 == 1) {
            xe = xe * x;
        }
        return xe;
    }
}
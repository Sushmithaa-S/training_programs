import java.util.Scanner;

public class PrimePairsDifferenceSix {

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;
        
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    public static void findPrimePairs(int lower, int upper) {
        boolean found = false;
        System.out.println("Prime pairs with a difference of 6 in range [" + lower + ", " + upper + "]:");

        for (int i = lower; i <= upper - 6; i++) {
            if (isPrime(i) && isPrime(i + 6)) {
                System.out.println("(" + i + ", " + (i + 6) + ")");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Prime Pairs found.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter lower bound (L): ");
        int L = scanner.nextInt();
        System.out.print("Enter upper bound (R): ");
        int R = scanner.nextInt();

        findPrimePairs(L, R);

        scanner.close();
    }
}

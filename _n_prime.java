package java_basics;
import java.util.Scanner;

public class _n_prime {
	public static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.print("Prime numbers up to " + n + ": ");
        for (int i = 1; i <= n; i++) {
            if (isPrime(i)) System.out.print(i + " ");
        }
    }

}

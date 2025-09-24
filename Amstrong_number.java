package java_basics;
import java.util.Scanner;

public class Amstrong_number {
	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int n = sc.nextInt();

    int temp = n, sum = 0;
    int digits = String.valueOf(n).length();

    while (n > 0) {
        int d = n % 10;
        sum += Math.pow(d, digits);
        n /= 10;
    }

    if (sum == temp)
        System.out.println(temp + " is an Armstrong number");
    else
        System.out.println(temp + " is Not an Armstrong number");
}

}

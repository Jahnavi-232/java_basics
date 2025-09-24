package java_basics;
import java.util.Scanner;

public class palindrome {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int temp = n, rev = 0;
        while (n > 0) {
            rev = rev * 10 + n % 10;
            n /= 10;
        }

        if (rev == temp)
            System.out.println(temp + " is a Palindrome");
        else
            System.out.println(temp + " is Not a Palindrome");
    }

}

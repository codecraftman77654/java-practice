
import java.util.Scanner;

public class palindrome {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number : ");
        int num = sc.nextInt();

        int original = num;
        int reverse = 0;
        num = Math.abs(num);

        while (num > 0) {
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        if (original == reverse) {
            System.out.println("The number is palindrome.");
        } else {
            System.out.println("This number is not palindrome.");
        }

        sc.close();
    }
}


import java.util.Scanner;

public class lcm {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number : ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number : ");
        int num2 = sc.nextInt();

        int product = num1 * num2;

        int max = Math.max(num1, num2);

        for (int i = max; i <= product; i += max) {
            if (i % num1 == 0 && i % num2 == 0) {
                System.out.println("LCM is " + i);
                break;
            }
        }
        sc.close();
    }
}

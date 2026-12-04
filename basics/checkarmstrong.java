
import java.util.Scanner;

public class checkarmstrong {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print(" Enter the number :  ");
        int num = sc.nextInt();

        int original = num;
        int temp = num;
        int count = 0;
        int sum = 0;

        // count  the digit 
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        // handle zero
        if (num == 0) {
            count = 1;
        }

        temp = num;

        // calculate armstrong sum
        while (temp > 0) {
            int digit = temp % 10;
            sum += (int) Math.pow(digit, count);
            temp = temp / 10;
        }

        if (original == sum) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an armstrong number.");
        }
        sc.close();
    }
}

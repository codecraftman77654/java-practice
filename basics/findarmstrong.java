
import java.util.Scanner;

public class findarmstrong {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter till where you want to print armstrong : ");
        int num = sc.nextInt();

        for (int i = 1; i <= num; i++) {

            int temp = i;
            int count = 0;
            int sum = 0;

            // count  the digit 
            while (temp > 0) {
                count++;
                temp = temp / 10;
            }
            temp = i;

            // // handle zero
            // if (num == 0) {
            //     count = 1;
            // }
            // calculate armstrong sum
            while (temp > 0) {
                int digit = temp % 10;
                sum += (int) Math.pow(digit, count);
                temp = temp / 10;
            }

            if (sum == i) {
                System.out.println(i);
            }
        }
        sc.close();
    }
}


import java.util.Scanner;

public class PerfectNumbers {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int num = 1; num <= n; num++) {

            int sum = 0;

            for (int i = 1; i < num; i++) {
                if (num % i == 0) {
                    sum += i;
                }
            }

            if (sum == num && num > 0) {
                System.out.println(num);
            }
        }

        sc.close();
    }
}

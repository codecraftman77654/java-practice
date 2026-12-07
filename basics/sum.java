
import java.util.Scanner;

public class sum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num;
        int sum = 0;

        while (true) {
            System.out.print("Enter a number ( 0 to stop) : ");
            num = sc.nextInt();

            if (num == 0) {
                break;
            }
            sum = sum + num;
        }
        System.out.println("sum =" + sum);
        sc.close();
    }
}

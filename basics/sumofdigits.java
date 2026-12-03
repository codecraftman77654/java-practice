
import java.util.Scanner;

public class sumofdigits {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the digit : ");
        int num = sc.nextInt();

        int count = 0;

        if (num == 0) {
            count = 0;
        } else {
            num = Maths.abs(num);
        }
    }
}


import java.util.Scanner;

public class invertedrightangled {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("enter the length of triangle : ");
        int len = sc.nextInt();

        for (int i = len; i >= 0; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
}

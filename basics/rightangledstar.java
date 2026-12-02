
import java.util.Scanner;

public class rightangledstar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of triangle : ");
        int len = sc.nextInt();

        // int j;
        for (int i = 1; i <= len; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" * ");
            }
            System.out.println();

        }
        sc.close();

    }
}

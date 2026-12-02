
import java.util.Scanner;

public class factorial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print(" Write the factorial of : ");
        int num = sc.nextInt();

        int fact = 1;
        if (num < 0) {
            System.out.println("Factorial is not defined for negative number. ");
        } else {
            for (int i = 1; i <= num; i++) {
                fact = fact * i;
            }
            System.out.println("Factorial of " + num + " = " + fact);
        }
        sc.close();
    }
}


import java.util.Scanner;

public class logical {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number :");
        int a = sc.nextInt();

        System.out.print("Enter second number :");
        int b = sc.nextInt();

        // logics....
        System.out.println(a >= 18 && a <= 60);
        System.out.println(b >= 18 || b <= 75);
        System.out.println(!(a > 18));

        sc.close();

    }
}

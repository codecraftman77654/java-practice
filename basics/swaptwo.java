
import java.util.Scanner;

public class swaptwo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first digit ");
        int a = sc.nextInt();

        System.out.print("Enter second digit : ");
        int b = sc.nextInt();

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("The value of first digit after swapping is : " + a);
        System.out.println("The value of second digit after swapping is  : " + b);

        sc.close();

    }
}

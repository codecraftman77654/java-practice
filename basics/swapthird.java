
import java.util.Scanner;

public class swapthird {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first number : ");
        int a = sc.nextInt();

        System.out.print("Enter the second number : ");
        int b = sc.nextInt();

        int c = b;
        b = a;
        a = c;

        System.out.println(" The value of first number  is : " + a + " After swapping. ");
        System.out.println("The value of second number is : " + b + " After swapping.");

        sc.close();
    }
}

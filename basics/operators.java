
import java.util.Scanner;

public class operators {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number :");
        int num1 = sc.nextInt();

        System.out.print("Enter second number : ");
        int num2 = sc.nextInt();

        int sum = num1 + num2;
        int sub = num1 - num2;
        int mul = num1 * num2;
        double div = num1 / num2;
        int mod = num1 % num2;

        // operators 
        System.out.println("Addition is -> " + sum);
        System.out.println("Subtraction is -> " + sub);
        System.out.println("Multiplication is ->" + mul);
        System.out.println("Division is ->" + div);
        System.out.println("Remainder is ->" + mod);

        sc.close();

    }
}

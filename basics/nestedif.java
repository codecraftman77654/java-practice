
import java.util.Scanner;

public class nestedif {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age :");
        int age = sc.nextInt();

        System.out.print("Are you indian ? (True/false) ");
        boolean nationality = sc.nextBoolean();

        if (age >= 18) {
            if (nationality == true) {
                System.out.println("You are eligible to vote.");
            }
        } else {
            System.out.println("You are NOT eligible to vote.");
        }
        sc.close();
    }
}

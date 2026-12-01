
import java.util.Scanner;

public class detail {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name :");
        String name = sc.nextLine();

        System.out.print("Enter your age :");
        int age = sc.nextInt();

        sc.nextLine(); // consume nextline leftover.

        System.out.print("Enter your college name :");
        String clg = sc.nextLine();

        System.out.print("Enter your cgpa :");
        float cgpa = sc.nextFloat();

        System.out.println("*******************************************");

        System.out.println("Your name is " + name);
        System.out.println("Your age is " + age);
        System.out.println("Your college name is " + clg);
        System.out.println("Your cgpa is " + cgpa);

        sc.close();
    }
}

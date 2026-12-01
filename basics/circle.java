
import java.util.Scanner;

public class circle {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the radius of the circle : ");
        float radius = sc.nextFloat();

        double area = 3.14 * radius * radius;
        double circumference = 2 * 3.14 * radius;

        System.out.println("The area of the circle is : " + area + " sq unit");
        System.out.println("The circumference of the circle is: " + circumference + " unit");

        sc.close();
    }
}

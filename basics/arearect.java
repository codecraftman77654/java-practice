
import java.util.Scanner;

public class arearect {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length of rectangle :");
        float length = sc.nextFloat();

        System.out.print("Enter bridth of rectangle :");
        float breadth = sc.nextFloat();

        float area = length * breadth;
        float perimeter = 2 * (length + breadth);

        System.out.println("The area of rectangle is : " + area + "sq unit");
        System.out.println("The perimeter of rectangle is : " + perimeter + "unit");

        sc.close();
    }
}

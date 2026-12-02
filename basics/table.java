
import java.util.Scanner;

public class table {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Write the table of : ");
        int num = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " * " + i + " = " + (num * i));
        }
        sc.close();
    }
}

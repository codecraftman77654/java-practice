
import java.util.Scanner;

public class oneton {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number till where you want to count :");
        int num = sc.nextInt();

        int i = 1;
        for (i = 1; i <= num; i++) {
            System.out.println(i);
        }

        sc.close();
    }
}

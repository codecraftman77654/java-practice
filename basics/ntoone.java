
import java.util.Scanner;

public class ntoone {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number for reverse count :");
        int num = sc.nextInt();
        // int i = num;
        for (int i = num; i >= 1; i--) {
            System.out.println(i);
        }
        sc.close();
    }
}

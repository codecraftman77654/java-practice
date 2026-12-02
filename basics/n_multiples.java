
import java.util.Scanner;

public class n_multiples {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print(" which number's multiple you want : ");
        int num = sc.nextInt();

        System.out.print("How many multiple you want : ");
        int mul = sc.nextInt();

        for (int i = 1; i <= mul; i++) {
            System.out.println(num * i);
        }
        sc.close();
    }
}

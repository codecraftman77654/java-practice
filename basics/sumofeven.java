
import java.util.Scanner;

public class sumofeven {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Entyer the number : ");
        int num = sc.nextInt();

        int sum = 0;

        for (int i = 1; i <= num; i++) {
            if (i % 2 == 0) {
                sum = sum + i;
            }
        }
        System.out.println(sum);
        sc.close();
    }
}

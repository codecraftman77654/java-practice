
import java.util.Scanner;

public class divisibility {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print(" Check divisibility of 5 from 1 to : ");
        int num = sc.nextInt();

        int count = 0;
        for (int i = 1; i <= num; i++) {
            if (i % 5 == 0) {
                count++;
                //System.out.println(i);
            }
        }
        System.out.println("Total number divisible by 5 : " + count);
        sc.close();
    }
}

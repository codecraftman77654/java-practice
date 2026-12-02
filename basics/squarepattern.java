
import java.util.Scanner;

public class squarepattern {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("length of star : ");
        int num = sc.nextInt();

        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num; j++) {
                System.out.print(" * ");
            }
            System.out.println();
        }
        sc.close();
    }

}

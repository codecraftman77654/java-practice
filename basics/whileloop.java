
import java.util.Scanner;

public class whileloop {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the repetition value : ");
        int num = sc.nextInt();

        int i = 1;

        while (i <= num) {
            System.out.println("Aham Brahmashmi");
            i++;
        }

        sc.close();
    }
}

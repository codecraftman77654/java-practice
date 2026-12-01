
import java.util.Scanner;

public class temperature {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter temperature (in celcius)  :");
        float temp = sc.nextFloat();

        float farenheit = (temp * 9 / 5) + 32;

        System.out.println(" The temperature in Fahrenheit is : " + farenheit + " degree fahrenheit.");

        sc.close();
    }
}

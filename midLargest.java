
import java.util.Scanner;

public class midLargest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a, b, c;

        System.out.print("Enter three numbers: ");
        a = input.nextInt();
        b = input.nextInt();
        c = input.nextInt();

        if (a >= b && a >= c) {
            System.out.println("Largest number = " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Largest number = " + b);
        } else {
            System.out.println("Largest number = " + c);
        }

        input.close();
    }
}
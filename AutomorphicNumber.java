
import java.util.Scanner;

public class AutomorphicNumber {

    static boolean isAutomorphic(int num) {

        if (num < 0) {
            return false;
        }

        long square = (long) num * num;
        long divisor = 1;

        int temp = num;

        while (temp > 0) {
            divisor *= 10;
            temp /= 10;
        }

        return square % divisor == num;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (isAutomorphic(num)) {
            System.out.println(num + " is an Automorphic Number.");
        } else {
            System.out.println(num + " is not an Automorphic Number.");
        }

        sc.close();
    }
}

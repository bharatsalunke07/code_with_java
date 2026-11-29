import java.util.Scanner;

public class ArmstrongNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int digits = String.valueOf(Math.abs(num)).length();
        long sum = 0;

        if (num < 0) {
            System.out.println(num + " is not an Armstrong Number.");
        } else {

            int temp = num;

            while (temp != 0) {

                int digit = temp % 10;

                sum += (long) Math.pow(digit, digits);

                temp = temp / 10;
            }

            if (sum == original) {
                System.out.println(original + " is an Armstrong Number.");
            } else {
                System.out.println(original + " is not an Armstrong Number.");
            }
        }

        sc.close();
    }
}
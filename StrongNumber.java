import java.util.Scanner;

public class StrongNumber {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int original = num;
        int sum = 0;

        if (num < 0) {

            System.out.println(num + " is not a Strong Number.");

        } else {

            int temp = num;

            while (temp != 0) {

                int digit = temp % 10;
                int factorial = 1;

                for (int i = 1; i <= digit; i++) {
                    factorial = factorial * i;
                }

                sum = sum + factorial;

                temp = temp / 10;
            }

            if (sum == original) {
                System.out.println(original + " is a Strong Number.");
            } else {
                System.out.println(original + " is not a Strong Number.");
            }
        }

        sc.close();
    }
}
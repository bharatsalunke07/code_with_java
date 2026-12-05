import java.util.Scanner;

public class StrongNumbersInRange {

    static int factorial(int digit) {

        int fact = 1;

        for (int i = 1; i <= digit; i++) {
            fact = fact * i;
        }

        return fact;
    }

    static boolean isStrong(int num) {

        if (num < 0) {
            return false;
        }

        int original = num;
        int sum = 0;

        while (num != 0) {

            int digit = num % 10;

            sum += factorial(digit);

            num = num / 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        if (start > end) {
            System.out.println("Invalid range. Starting number must be less than or equal to ending number.");
        } else {

            System.out.println("Strong numbers between " + start + " and " + end + ":");

            for (int num = start; ; num++) {

                if (isStrong(num)) {
                    System.out.print(num + " ");
                }

                if (num == end || num == Integer.MAX_VALUE) {
                    break;
                }
            }
        }

        sc.close();
    }
}
import java.util.Scanner;

public class ArmstrongNumbersInRange {

    static boolean isArmstrong(int num) {

        if (num < 0) {
            return false;
        }

        int digits = String.valueOf(num).length();
        int temp = num;
        long sum = 0;

        while (temp != 0) {

            int digit = temp % 10;

            sum += (long) Math.pow(digit, digits);

            temp = temp / 10;
        }

        return sum == num;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        System.out.println("Armstrong numbers between " + start + " and " + end + ":");

        for (int num = start; ; num++) {

            if (isArmstrong(num)) {
                System.out.print(num + " ");
            }

            if (num == end || num == Integer.MAX_VALUE) {
                break;
            }
        }

        sc.close();
    }
}
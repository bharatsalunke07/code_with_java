import java.util.Scanner;

public class PerfectNumbersInRange {

    static boolean isPerfect(int num) {

        if (num <= 1) {
            return false;
        }

        int sum = 0;

        for (int i = 1; i <= num / 2; i++) {

            if (num % i == 0) {
                sum += i;
            }
        }

        return sum == num;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter ending number: ");
        int end = sc.nextInt();

        System.out.println("Perfect numbers between " + start + " and " + end + ":");

        for (int num = start; ; num++) {

            if (isPerfect(num)) {
                System.out.print(num + " ");
            }

            if (num == end || num == Integer.MAX_VALUE) {
                break;
            }
        }

        sc.close();
    }
}
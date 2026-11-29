import java.util.Scanner;

public class FibonacciSeries {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of terms: ");
        int n = sc.nextInt();

        long first = 0;
        long second = 1;

        if (n <= 0) {
            System.out.println("Please enter a positive number of terms.");
        } else {

            System.out.println("Fibonacci Series:");

            for (int i = 1; i <= n; i++) {

                System.out.print(first + " ");

                long next = first + second;

                first = second;
                second = next;
            }
        }

        sc.close();
    }
}
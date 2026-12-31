
import java.util.Scanner;

public class CheckStringRotation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String str1 = sc.nextLine();

        System.out.print("Enter second string: ");
        String str2 = sc.nextLine();

        // Check whether both strings have equal length
        if (str1.length() != str2.length()) {

            System.out.println("Strings are not rotations of each other.");

        } else {

            // Combine the first string with itself
            String combined = str1 + str1;

            // Check whether the second string exists in combined string
            if (combined.contains(str2)) {

                System.out.println("Strings are rotations of each other.");

            } else {

                System.out.println("Strings are not rotations of each other.");
            }
        }

        sc.close();
    }
}

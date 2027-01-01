
import java.util.Scanner;

public class FindDuplicateCharacters {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean found = false;

        System.out.println("Duplicate characters:");

        // Check each character
        for (int i = 0; i < str.length(); i++) {

            int count = 1;

            // Check whether character appeared earlier
            boolean alreadyChecked = false;

            for (int k = 0; k < i; k++) {
                if (str.charAt(i) == str.charAt(k)) {
                    alreadyChecked = true;
                    break;
                }
            }

            if (alreadyChecked) {
                continue;
            }

            // Count occurrences of current character
            for (int j = i + 1; j < str.length(); j++) {

                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            // Display only duplicate characters
            if (count > 1) {
                System.out.println(str.charAt(i) + " = " + count);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No duplicate characters found.");
        }

        sc.close();
    }
}

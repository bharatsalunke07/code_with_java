
import java.util.Scanner;

public class MaximumOccurringCharacter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int maxCount = 0;
        char maxChar = '\0';

        for (int i = 0; i < str.length(); i++) {

            int count = 0;
            char ch = str.charAt(i);

            // Count occurrences of the current character
            for (int j = 0; j < str.length(); j++) {

                if (ch == str.charAt(j)) {
                    count++;
                }
            }

            // Update maximum frequency
            if (count > maxCount) {
                maxCount = count;
                maxChar = ch;
            }
        }

        if (str.isEmpty()) {
            System.out.println("String is empty.");
        } else {
            System.out.println("Maximum occurring character: " + maxChar);
            System.out.println("Frequency: " + maxCount);
        }

        sc.close();
    }
}

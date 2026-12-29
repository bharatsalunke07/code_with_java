
import java.util.Scanner;

public class MinimumOccurringCharacter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int minCount = str.length() + 1;
        char minChar = '\0';

        for (int i = 0; i < str.length(); i++) {

            int count = 0;
            char ch = str.charAt(i);

            // Count occurrences of the current character
            for (int j = 0; j < str.length(); j++) {

                if (ch == str.charAt(j)) {
                    count++;
                }
            }

            // Update minimum frequency
            if (count < minCount) {
                minCount = count;
                minChar = ch;
            }
        }

        if (str.isEmpty()) {
            System.out.println("String is empty.");
        } else {
            System.out.println("Minimum occurring character: " + minChar);
            System.out.println("Frequency: " + minCount);
        }

        sc.close();
    }
}

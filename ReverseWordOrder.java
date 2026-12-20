
import java.util.Scanner;

public class ReverseWordOrder {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().trim();

        if (str.isEmpty()) {

            System.out.println("No words found.");

        } else {

            String[] words = str.split("\\s+");

            StringBuilder reversed = new StringBuilder();

            for (int i = words.length - 1; i >= 0; i--) {

                reversed.append(words[i]);

                if (i > 0) {
                    reversed.append(" ");
                }
            }

            System.out.println("Reversed word order: " + reversed);
        }

        sc.close();
    }
}

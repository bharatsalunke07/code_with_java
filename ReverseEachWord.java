
import java.util.Scanner;

public class ReverseEachWord {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine();

        String[] words = str.split(" ", -1);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            StringBuilder reversed = new StringBuilder();

            for (int j = words[i].length() - 1; j >= 0; j--) {

                reversed.append(words[i].charAt(j));
            }

            result.append(reversed);

            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        System.out.println("Reversed words: " + result);

        sc.close();
    }
}

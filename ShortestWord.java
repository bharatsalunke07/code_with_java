
import java.util.Scanner;

public class ShortestWord {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String str = sc.nextLine().trim();

        if (str.isEmpty()) {

            System.out.println("No words found.");

        } else {

            String[] words = str.split("\\s+");

            String shortest = words[0];

            for (int i = 1; i < words.length; i++) {

                if (words[i].length() < shortest.length()) {
                    shortest = words[i];
                }
            }

            System.out.println("Shortest word: " + shortest);
            System.out.println("Length: " + shortest.length());
        }

        sc.close();
    }
}

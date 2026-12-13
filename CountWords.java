
import java.util.Scanner;

public class CountWords {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Remove leading and trailing spaces
        str = str.trim();

        int count = 0;

        if (!str.isEmpty()) {

            String[] words = str.split("\\s+");

            count = words.length;
        }

        System.out.println("Total words: " + count);

        sc.close();
    }
}
